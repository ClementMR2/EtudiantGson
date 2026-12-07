package fr.btsciel.etudiantgson

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import fr.btsciel.etudiantgson.databinding.MainActivityBinding
import fr.btsciel.etudiantgson.pojo.Item
import fr.btsciel.etudiantgson.pojo.ItemViewModel
import fr.btsciel.etudiantgson.pojo.Items
import fr.btsciel.etudiantgson.retrofit.APIRetroFit
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    lateinit var binding : MainActivityBinding
    lateinit var viewModel: ItemViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        viewModel = ViewModelProvider(this).get(ItemViewModel::class.java)

        binding = DataBindingUtil.setContentView(this, R.layout.main_activity)
        binding.itemVar = viewModel
        binding.lifecycleOwner = this@MainActivity

        // On utilise le scope car on appelle une coroutine
        lifecycleScope.launch {
            try {
                val response = APIRetroFit.retrofit.getAllEtudiants()

                if (response.isSuccessful) {
                    val etudiant = response.body()?.etudiants?.get(0)

                    if (etudiant != null) {
                        viewModel.updateItem(etudiant)
                        Log.d("testEtu", "Info : ${viewModel.item.value}")
                    }
                } else {
                    Log.d("testEtu", "Erreur HTTP : ${response.errorBody()?.string()}")
                }

            } catch (e: Exception) {
                Log.d("testEtu", "Erreur : ", e)
            }
        }

    }
}

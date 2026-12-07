package fr.btsciel.etudiantgson.pojo

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ItemViewModel : ViewModel() {
    private val _item = MutableLiveData(Item())
    val item: LiveData<Item> get() = _item

    init {
        _item.value = Item()
    }

    fun updateItem(item: Item) {
        _item.value = item
    }
}
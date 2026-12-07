package fr.btsciel.etudiantgson.retrofit

import fr.btsciel.etudiantgson.pojo.Item
import fr.btsciel.etudiantgson.pojo.Items
import retrofit2.Response
import retrofit2.http.GET

interface Services {
    @GET("etudiants")
    suspend fun getAllEtudiants(): Response<Items>

    suspend fun getEtudiant(id: Int): Item? {
        val response = getAllEtudiants()

        return if (response.isSuccessful) {
            response.body()?.etudiants?.find { it?.id == id }
        } else {
            null
        }
    }
}

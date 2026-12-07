package fr.btsciel.etudiantgson.pojo

import com.google.gson.annotations.SerializedName

data class Items(

	@field:SerializedName("etudiants")
	val etudiants: List<Item?>? = null
)
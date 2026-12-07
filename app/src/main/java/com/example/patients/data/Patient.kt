package com.example.patients.data

import kotlinx.serialization.Serializable

// EXEMPLE : supprimez ce fichier et gardez VOTRE classe Patient du chapitre 4.
// Elle doit avoir : id (String?), nom, prenom, age.
@Serializable
data class Patient(
    val id: String? = null,
    val nom: String,
    val prenom: String,
    val age: Int
)

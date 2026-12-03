package com.example.fjgd_damflixfase7.model

import com.google.firebase.firestore.DocumentId

/**
 * Modelo de documento almacenado en la colección "peliculas" de Cloud Firestore.
 *
 * Firebase necesita que todos los atributos tengan valor por defecto para poder
 * deserializar los documentos de la nube a objetos Kotlin.
 */
data class PeliculaCloud(
    @DocumentId val id: String = "", // Firestore inyecta aquí el ID único del documento
    val titulo: String = "",
    val director: String = "",
    val anio: Int = 0,
    val esVista: Boolean = false,
    val esFavorita: Boolean = false,
    val posterUrl: String = ""
)

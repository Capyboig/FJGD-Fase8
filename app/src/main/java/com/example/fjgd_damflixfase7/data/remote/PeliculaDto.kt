package com.example.fjgd_damflixfase7.data.remote

import com.example.fjgd_damflixfase7.model.PeliculaCloud
import com.google.gson.annotations.SerializedName

// 1. DTO ajustado al JSON real de TVMaze API
data class PeliculaDto(
    @SerializedName("id") val remoteId: Int,
    @SerializedName("name") val name: String,
    @SerializedName("premiered") val premiered: String?, // Formato "YYYY-MM-DD"
    @SerializedName("network") val network: NetworkDto?,
    @SerializedName("image") val image: ImageDto?
)

data class NetworkDto(
    @SerializedName("name") val name: String?
)

data class ImageDto(
    @SerializedName("medium") val medium: String?,
    @SerializedName("original") val original: String?
)

// Wrapper para el endpoint de búsqueda (/search/shows?q=...)
data class SearchResultDto(
    @SerializedName("score") val score: Double,
    @SerializedName("show") val show: PeliculaDto
)

// Función Mapper: transforma el JSON anidado de TVMaze en nuestro modelo limpio de dominio
fun PeliculaDto.toDomain(): PeliculaCloud {
    val anioEstreno = this.premiered?.take(4)?.toIntOrNull() ?: 2024
    val cadenaOProductora = this.network?.name ?: "Producción Streaming"

    return PeliculaCloud(
        titulo = this.name.trim(),
        director = cadenaOProductora,
        anio = anioEstreno,
        esVista = false,
        esFavorita = false,
        posterUrl = this.image?.medium.orEmpty()
    )
}

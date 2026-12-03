package com.example.fjgd_damflixfase7.View

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Public
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.fjgd_damflixfase7.R

sealed class Ruta(val path: String, val labelRes: Int, val icon: ImageVector) {
    object Inicio : Ruta("inicio", R.string.menu_inicio, Icons.Filled.Home)
    object Catalogo : Ruta("catalogo", R.string.menu_catalogo, Icons.Filled.List)
    object Formulario : Ruta("alta", R.string.menu_alta, Icons.Filled.Add)
    object Explorar : Ruta("explorar", R.string.menu_explorar, Icons.Filled.Public)

    // Rutas dinámicas con parámetro String (ID de documento en Firestore)
    object Detalle : Ruta("detalle/{peliculaId}", R.string.menu_catalogo, Icons.Filled.Info) {
        fun crearRuta(peliculaId: String) = "detalle/$peliculaId"
    }

    object Editar : Ruta("editar/{peliculaId}", R.string.titulo_editar_pelicula, Icons.Filled.Edit) {
        fun crearRuta(peliculaId: String) = "editar/$peliculaId"
    }
}

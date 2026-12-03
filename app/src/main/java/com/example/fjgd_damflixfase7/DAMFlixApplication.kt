package com.example.fjgd_damflixfase7

import android.app.Application
import com.example.fjgd_damflixfase7.data.FirestorePeliculaRepository
import com.example.fjgd_damflixfase7.model.AppDatabase
import com.example.fjgd_damflixfase7.model.PeliculaRepository

class DAMFlixApplication : Application() {
    // Room (Fase 7): se conserva para no romper el código anterior
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { PeliculaRepository(database.peliculaDao()) }

    // Cloud Firestore (Fase 8)
    val firestoreRepository by lazy { FirestorePeliculaRepository() }
}

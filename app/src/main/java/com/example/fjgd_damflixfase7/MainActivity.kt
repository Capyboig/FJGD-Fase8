package com.example.fjgd_damflixfase7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fjgd_damflixfase7.View.AppDamflixMainScreen
import com.example.fjgd_damflixfase7.ui.theme.FJGDDamflixFase7Theme
import com.example.fjgd_damflixfase7.ui.viewmodel.ExplorarViewModel
import com.example.fjgd_damflixfase7.ui.viewmodel.ExplorarViewModelFactory
import com.example.fjgd_damflixfase7.ui.viewmodel.FirestorePeliculaViewModel
import com.example.fjgd_damflixfase7.ui.viewmodel.FirestorePeliculaViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val app = application as DAMFlixApplication
        val firestoreFactory = FirestorePeliculaViewModelFactory(app.firestoreRepository)
        val explorarFactory = ExplorarViewModelFactory(app.firestoreRepository)

        setContent {
            FJGDDamflixFase7Theme {
                val firestoreViewModel: FirestorePeliculaViewModel =
                    viewModel(factory = firestoreFactory)
                val explorarViewModel: ExplorarViewModel =
                    viewModel(factory = explorarFactory)

                AppDamflixMainScreen(
                    firestoreViewModel = firestoreViewModel,
                    explorarViewModel = explorarViewModel
                )
            }
        }
    }
}

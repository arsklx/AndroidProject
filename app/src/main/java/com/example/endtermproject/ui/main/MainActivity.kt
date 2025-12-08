package com.example.endtermproject.ui.main


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.endtermproject.BuildConfig
import com.example.endtermproject.network.ApiClient
import com.example.endtermproject.repository.MovieRepository

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Create API and repository manually (or inject)
        val apiKey = BuildConfig.TMDB_API_KEY
        val api = ApiClient.create(apiKey)
        val repo = MovieRepository(api)

        setContent {
            val vm: MainViewModel = viewModel(factory = MainViewModelFactory(repo))
            MainScreen(vm)
        }
    }
}

package com.example.endtermproject.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.endtermproject.model.Movie
import com.example.endtermproject.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed interface UiState {
    object Loading : UiState
    data class Success(val movies: List<Movie>) : UiState
    data class Error(val message: String) : UiState
}

class MainViewModel(private val repo: MovieRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState

    private var currentCategory: String = "popular"

    init {
        loadMovies("popular")
    }

    fun loadMovies(category: String) {
        currentCategory = category
        _uiState.value = UiState.Loading

        viewModelScope.launch {
            try {
                val response = when (category) {
                    "popular" -> repo.getPopularMovies()
                    "trending" -> repo.getTrendingMovies()
                    "top_rated" -> repo.getTopRatedMovies()
                    else -> repo.getPopularMovies()
                }

                _uiState.value = UiState.Success(response.results)

            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.localizedMessage ?: "Unknown error")
            }
        }
    }

    fun search(query: String) {
        if (query.isBlank()) {
            // return to selected category
            loadMovies(currentCategory)
            return
        }

        _uiState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val response = repo.searchMovies(query)
                _uiState.value = UiState.Success(response.results)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.localizedMessage ?: "Search error")
            }
        }
    }
}

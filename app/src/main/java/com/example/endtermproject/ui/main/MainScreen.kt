package com.example.endtermproject.ui.main


import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.endtermproject.model.Movie

@Composable
fun MainScreen(vm: MainViewModel) {
    val state by vm.uiState.collectAsState()

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colors.background) {
        when (state) {
            UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            is UiState.Error -> {
                Text((state as UiState.Error).message)
            }
            is UiState.Success -> {
                MovieList((state as UiState.Success).movies) { movie ->
                    // TODO: navigate to details
                }
            }
        }
    }
}

@Composable
fun MovieList(movies: List<Movie>, onClick: (Movie) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(movies) { movie ->
            MovieRow(movie, onClick)
        }
    }
}

@Composable
fun MovieRow(movie: Movie, onClick: (Movie) -> Unit) {
    val posterUrl = "https://image.tmdb.org/t/p/w500${movie.posterPath}"
    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(8.dp)
        .clickable { onClick(movie) }
    ) {
        Image(
            painter = rememberAsyncImagePainter(posterUrl),
            contentDescription = movie.title,
            modifier = Modifier.size(100.dp)
        )
        Spacer(Modifier.width(8.dp))
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(movie.title, style = MaterialTheme.typography.h6)
            Spacer(Modifier.height(4.dp))
            Text("Rating: ${movie.voteAverage}")
            Spacer(Modifier.height(4.dp))
            Text(movie.releaseDate ?: "Unknown")
        }
    }
}

package com.example.endtermproject.ui.main


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.endtermproject.model.Movie

@Composable
fun MainScreen(vm: MainViewModel) {
    val state by vm.uiState.collectAsState()
    var selectedCategory by remember { mutableStateOf("popular") }
    var search by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF1C1C1C), Color(0xFF101010), Color(0xFF000000))
                )
            )
    ) {
        Column {
            androidx.compose.material.TextField(
                value = search,
                onValueChange = { search = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                placeholder = { Text("Search movies...") },
                colors = TextFieldDefaults.textFieldColors(
                    backgroundColor = Color.White,
                    textColor = Color.Black,
                    cursorColor = Color(0xFFFF9800),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )

            )
            // CATEGORY SELECTOR
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                CategoryButton("Popular", selectedCategory == "popular") {
                    selectedCategory = "popular"
                    vm.loadMovies("popular")
                }

                CategoryButton("Trending", selectedCategory == "trending") {
                    selectedCategory = "trending"
                    vm.loadMovies("trending")
                }

                CategoryButton("Top Rated", selectedCategory == "top_rated") {
                    selectedCategory = "top_rated"
                    vm.loadMovies("top_rated")
                }
            }

            when (state) {
                UiState.Loading -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }

                is UiState.Error -> {
                    Text((state as UiState.Error).message)
                }

                is UiState.Success -> {
                    val movies = (state as UiState.Success).movies
                    val filtered = movies.filter {
                        it.title.contains(search, ignoreCase = true)
                    }

                    // use filtered list
                    MovieList(filtered) { movie ->
                        // TODO: navigate to details
                    }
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

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.Gray)
            .clickable { onClick(movie) }
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = rememberAsyncImagePainter(posterUrl),
            contentDescription = movie.title,
            modifier = Modifier
                .size(110.dp)
                .clip(RoundedCornerShape(12.dp))
        )

        Spacer(Modifier.width(12.dp))

        Column {
            Text(movie.title, style = MaterialTheme.typography.h6, color = Color.Black)
            Text("⭐ ${movie.voteAverage}", color = Color.LightGray)
            Text(movie.releaseDate ?: "Unknown", color = Color.Gray)
        }
    }
}

@Composable
fun CategoryButton(text: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (selected) Color(0xFFFF9800) else Color.DarkGray)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text,
            color = if (selected) Color.White else Color.White
        )
    }
}



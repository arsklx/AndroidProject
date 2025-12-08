package com.example.endtermproject.repository

import com.example.endtermproject.network.TMDPApi
import com.example.endtermproject.model.Movie

class MovieRepository(private val api: TMDPApi) {
    suspend fun getPopularMovies(page: Int = 1) = api.getPopularMovies(page)
    suspend fun getMovieDetails(movieId: Int) = api.getMovieDetails(movieId)
    suspend fun searchMovies(query: String, page: Int = 1) = api.searchMovies(query, page)
    suspend fun getTrendingMovies() = api.getTrendingMovies()

    suspend fun getTopRatedMovies(page: Int = 1) = api.getTopRatedMovies(page)

    suspend fun searchMovies(query: String) = api.searchMovies(query)

}
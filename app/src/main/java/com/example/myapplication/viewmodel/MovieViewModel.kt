package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.detailscreen.model.MovieDetail
import com.example.myapplication.network.TrendingMoviesResponse
import com.example.myapplication.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {
    private val _trendingMovies = MutableStateFlow<TrendingMoviesResponse?>(null)
    val trendingMovies: StateFlow<TrendingMoviesResponse?> = _trendingMovies

    private val _movieDetail = MutableStateFlow<MovieDetail?>(null)
    val movieDetail: StateFlow<MovieDetail?> = _movieDetail

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun fetchTrendingMovies() {
        _isLoading.value = true
        viewModelScope.launch {
            _trendingMovies.value = repository.getTrendingMovies()
            _isLoading.value = false
        }
    }

    fun fetchMovieDetail(movieId: String) {
        _isLoading.value = true
        viewModelScope.launch {
            _movieDetail.value = repository.getMovieDetail(movieId)
            _isLoading.value = false
        }
    }
}


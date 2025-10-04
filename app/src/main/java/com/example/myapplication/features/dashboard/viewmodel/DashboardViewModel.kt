package com.example.myapplication.features.dashboard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.core.repositary.MovieRepository
import com.example.myapplication.features.dashboard.model.TrendingMoviesResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _trendingMovies = MutableStateFlow<TrendingMoviesResponse?>(null)
    val trendingMovies: StateFlow<TrendingMoviesResponse?> = _trendingMovies

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun fetchTrendingMovies() {
        _isLoading.value = true
        viewModelScope.launch {
            _trendingMovies.value = repository.getTrendingMovies()
            _isLoading.value = false
        }
    }
}
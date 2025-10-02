package com.example.myapplication.detailscreen.model

data class MovieDetail(
    val id: Int,
    val title: String?,
    val overview: String?,
    val backdrop_path: String?,
    val release_date: String?,
    val vote_average: Double?
)
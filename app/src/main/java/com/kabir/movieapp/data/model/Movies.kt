package com.kabir.movieapp.data.model

data class Movies(
    val page: Int =1,
    val results: List<Result> = emptyList(),
    val total_pages: Int = 0,
    val total_results: Int = 0
)
package com.kabir.movieapp.data.model

data class HomeScreenMovies(
    val popular: Movies = Movies(),
    val trendy: Movies = Movies() ,
    val topRated: Movies = Movies(),
    val upcoming: Movies = Movies()
)

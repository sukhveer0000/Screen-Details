package com.kabir.movieapp.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.kabir.movieapp.data.model.MovieSection
import com.kabir.movieapp.movietype.MoviesTypes
import com.kabir.movieapp.viewModel.MovieViewModel

@Composable
fun MoviesScreen(navController: NavHostController) {
    val movieViewModel = viewModel<MovieViewModel>()
    val state = movieViewModel.state

    Surface(modifier = Modifier.fillMaxSize()) {
        val moviesTypeList = listOf(
            MovieSection(state.popular, "Popular Movies"),
            MovieSection(state.trendy, "Trendy Movies"),
            MovieSection(state.topRated, "Top Rated Movies"),
            MovieSection(state.upcoming, "Upcoming Movies")
        )
        LazyColumn(
            modifier = Modifier
                .padding(start = 10.dp, end = 10.dp)
                .statusBarsPadding()
        )
        {
            items(moviesTypeList.size) { index ->
                MoviesTypes(
                    navController,
                    movies = moviesTypeList[index].movies,
                    moviesTypeList[index].title
                )
            }

        }

    }
}
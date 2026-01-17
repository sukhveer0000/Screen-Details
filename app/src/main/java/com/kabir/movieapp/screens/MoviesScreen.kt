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
import com.kabir.movieapp.data.model.Movies
import com.kabir.movieapp.movietype.MoviesTypes
import com.kabir.movieapp.viewModel.MovieViewModel

@Composable
fun MoviesScreen(navController: NavHostController) {
    val movieViewModel = viewModel<MovieViewModel>()
    val state1 = movieViewModel.state1
    val state2 = movieViewModel.state2
    val state3 = movieViewModel.state3
    val state4 = movieViewModel.state4


    Surface(modifier = Modifier.fillMaxSize()) {
        val moviesTypeList = listOf(
            listOf(state1, "Popular Movies"),
            listOf(state2, "Trendy Movies"),
            listOf(state3, "Top Rated Movies"),
            listOf(state4, "Upcoming Movies")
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
                    popularMovies = moviesTypeList[index][0] as Movies,
                    moviesTypeList[index][1] as String
                )
            }

        }

    }
}
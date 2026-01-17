package com.kabir.movieapp.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kabir.movieapp.data.model.Movies
import com.kabir.movieapp.data.repository.Repository
import com.kabir.movieapp.utils.Constants
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class MovieViewModel : ViewModel() {
    val repository = Repository()
//    var id by mutableIntStateOf(0)
    var state1 by mutableStateOf(Movies())
    var state2 by mutableStateOf(Movies())
    var state3 by mutableStateOf(Movies())
    var state4 by mutableStateOf(Movies())


    init {
        viewModelScope.launch {
            val response = async { repository.getPopularMoviesList(Constants.API_KEY) }
            val response1 = async { repository.getTrendyMoviesList(Constants.API_KEY) }
            val response2 = async { repository.getTopRatedMoviesList(Constants.API_KEY) }
            val response3 = async { repository.getUpcomingMoviesList(Constants.API_KEY) }

            response.await().body()?.let {
                state1 = it
            }

            response1.await().body()?.let {
                state2 = it
            }

            response2.await().body()?.let {
                state3 = it
            }
            response3.await().body()?.let {
                state4 = it
            }

        }
    }


}
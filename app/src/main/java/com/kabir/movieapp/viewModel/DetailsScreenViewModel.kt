package com.kabir.movieapp.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kabir.movieapp.data.model.Result
import com.kabir.movieapp.data.repository.Repository
import com.kabir.movieapp.utils.Constants
import kotlinx.coroutines.launch

class DetailsScreenViewModel : ViewModel(){
    val repository = Repository()
    var id by mutableIntStateOf(0)
    var state5 by mutableStateOf(Result())

    fun loadMovieDetails(){
        viewModelScope.launch {
            val response4 =  repository.getMovieDetails(id, Constants.API_KEY)
            response4.body()?.let {
                state5 = it
            }
        }
    }



}
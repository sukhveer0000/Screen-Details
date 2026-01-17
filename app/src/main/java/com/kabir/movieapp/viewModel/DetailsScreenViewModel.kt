package com.kabir.movieapp.viewModel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.kabir.movieapp.data.model.Result
import com.kabir.movieapp.data.repository.Repository
import com.kabir.movieapp.utils.Constants
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers

class DetailsScreenViewModel : ViewModel() {
    val repository = Repository()
    val compositeDisposable = CompositeDisposable()
    var id by mutableIntStateOf(0)
    var state5 by mutableStateOf(Result())

    fun loadMovieDetails() {
        compositeDisposable.add(
            repository.getMovieDetails(id, Constants.API_KEY)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                    { data -> state5 = data },
                    { error -> Log.e("TAG", error.message.toString()) }
                )
        )

    }

    override fun onCleared() {
        compositeDisposable.clear()
        super.onCleared()
    }

}
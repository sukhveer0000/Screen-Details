package com.kabir.movieapp.data.repository

import com.kabir.movieapp.data.api.RetrofitInstance.api
import com.kabir.movieapp.data.model.Movies
import com.kabir.movieapp.data.model.Result
import retrofit2.Response

class Repository {

    suspend fun getPopularMoviesList(apiId: String): Response<Movies> {
        return api.getPopularMoviesList(apiId)
    }

    suspend fun getTrendyMoviesList(apiId: String): Response<Movies> {
        return api.getTrendyMoviesList(apiId)
    }

    suspend fun getTopRatedMoviesList(apiId: String): Response<Movies> {
        return api.getTopRatedMoviesList(apiId)
    }

    suspend fun getUpcomingMoviesList(apiId: String): Response<Movies> {
        return api.getUpcomingMoviesList(apiId)
    }

    suspend fun getMovieDetails(id: Int, apiId: String): Response<Result> {
        return api.getMovieDetails(id, apiId)
    }

}
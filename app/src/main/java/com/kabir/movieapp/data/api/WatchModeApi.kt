package com.kabir.movieapp.data.api

import com.kabir.movieapp.data.model.Movies
import com.kabir.movieapp.data.model.Result
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface WatchModeApi {
    @GET("movie/popular")
    suspend fun getPopularMoviesList(@Query("api_key") apiId: String): Response<Movies>

    @GET("movie/now_playing")
    suspend fun getTrendyMoviesList(@Query("api_key") apiId: String): Response<Movies>

    @GET("movie/top_rated")
    suspend fun getTopRatedMoviesList(@Query("api_key") apiId: String): Response<Movies>

    @GET("movie/upcoming")
    suspend fun getUpcomingMoviesList(@Query("api_key") apiId: String): Response<Movies>

    @GET("movie/{movie_id}")
    suspend fun getMovieDetails(
        @Path("movie_id") id: Int,
        @Query("api_key") apiId:String
    ): Response<Result>


}

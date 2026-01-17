package com.kabir.movieapp.data.api

import com.kabir.movieapp.data.model.Movies
import com.kabir.movieapp.data.model.Result
import io.reactivex.rxjava3.core.Single
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface WatchModeApi {
    @GET("movie/popular")
    fun getPopularMoviesList(@Query("api_key") apiId: String): Single<Movies>

    @GET("movie/now_playing")
    fun getTrendyMoviesList(@Query("api_key") apiId: String): Single<Movies>

    @GET("movie/top_rated")
    fun getTopRatedMoviesList(@Query("api_key") apiId: String): Single<Movies>

    @GET("movie/upcoming")
    fun getUpcomingMoviesList(@Query("api_key") apiId: String): Single<Movies>

    @GET("movie/{movie_id}")
    fun getMovieDetails(
        @Path("movie_id") id: Int,
        @Query("api_key") apiId:String
    ): Single<Result>


}

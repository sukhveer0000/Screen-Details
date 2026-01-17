package com.kabir.movieapp.data.repository

import com.kabir.movieapp.data.api.RetrofitInstance.api
import com.kabir.movieapp.data.model.HomeScreenMovies
import com.kabir.movieapp.data.model.Result
import io.reactivex.rxjava3.core.Single

class Repository {

    fun getHomeMovies(apiId: String) : Single<HomeScreenMovies> {
        return Single.zip(
            api.getPopularMoviesList(apiId),
            api.getTrendyMoviesList(apiId),
            api.getTopRatedMoviesList(apiId),
            api.getUpcomingMoviesList(apiId)
        ){popular,trendy, topRated, upcoming ->
            HomeScreenMovies(
                popular = popular,
                trendy = trendy,
                topRated = topRated,
                upcoming = upcoming
            )
        }
    }

    fun getMovieDetails(id: Int, apiId: String): Single<Result>{
        return api.getMovieDetails(id,apiId)
    }


}
package com.ayub.khosa.newsapplication.data.remote

import com.ayub.khosa.newsapplication.domain.model.News
import com.ayub.khosa.newsapplication.utils.Constants
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsAPIServices {

    @GET("top-headlines")
    suspend fun getAllNews(
        @Query("country") country:String="us",
        @Query("category") category:String,
        @Query("apiKey") apiKey:String= Constants.API_KEY
    ): News

    @GET("everything")
    suspend fun getNewsByName(
        @Query("q") q :String,
        @Query("apiKey") apiKey :String =Constants.API_KEY
    ):News

}


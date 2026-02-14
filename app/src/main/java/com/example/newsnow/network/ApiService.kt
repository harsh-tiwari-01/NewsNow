package com.example.newsnow.network // Or whatever your package is

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
// Make sure you have a NewsModel class defined
// import com.example.newsnow.model.NewsModel

interface  ApiService {
    //https://newsapi.org/v2/top-headlines?country=us&category=business&apiKey=YOUR_API_KEY_HERE
    // Server se data ko lete hai to get aur de rhe honge to post
    @GET("top-headlines")  //===> data le rhe ho server se
    suspend fun getTopHeadlines(

        @Query("country") country: String = "us",
        @Query("category") category: String = "business", // Corrected spelling
        @Query("apiKey") apiKey: String = "b838586cd75b48d9a9e73afa6e5a9958" // REMOVED the leading '='

    ): Response<NewsModel>
}
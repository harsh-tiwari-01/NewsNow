package com.example.newsnow.network

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

//  is object ko khi bhi cl kr skte ho hr jgh object ko bnana  nhi  hota hai
//https://newsapi.org/v2/top-headlines?country=us&category=business&apiKey=b838586cd75b48d9a9e73afa6e5a9958
//https://newsapi.org/v2/top-headlines?country=us&category=business&apiKey=b838586cd75b48d9a9e73afa6e5a9958
object RetrofitClint
{
    // ky ky ka,  krana hai btana hotahai
    val retrofit = Retrofit.Builder().baseUrl("https://newsapi.org/v2/").
            client(OkHttpClient.Builder().build()).
            addConverterFactory(GsonConverterFactory.create()).
            build().create(ApiService::class.java
            )
}
// clint request  lekr jata hai

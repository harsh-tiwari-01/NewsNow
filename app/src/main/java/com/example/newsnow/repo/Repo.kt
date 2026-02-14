package com.example.newsnow.repo

import com.example.newsnow.network.NewsModel
import com.example.newsnow.network.RetrofitClint
import retrofit2.Response


class Repo {
   suspend fun fetchNewsFromApi():Response<NewsModel>{
        return RetrofitClint.retrofit.getTopHeadlines()

    }
}
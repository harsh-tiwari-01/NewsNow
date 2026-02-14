package com.example.newsnow.viewModels


import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsnow.network.NewsModel
import com.example.newsnow.repo.Repo

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class NewsViewModels(): ViewModel()
{
    val res = mutableStateOf<NewsModel?>(null)
      val repo = Repo( )
    init {
        fetchData()
    }
    fun fetchData( )
    {
        viewModelScope.launch(Dispatchers.IO) {
            res.value = repo.fetchNewsFromApi().body()
        }
    }
}
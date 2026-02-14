package com.example.newsnow


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.newsnow.screen.HomeScreen
import com.example.newsnow.screen.nav.NavApp
import com.example.newsnow.ui.theme.NewsNowTheme
import com.example.newsnow.viewModels.NewsViewModels
//19 jun kl dekhna hai

class MainActivity : ComponentActivity() {
         override fun onCreate(savedInstanceState: Bundle?) { // <<< LINE 33
                 super.onCreate(savedInstanceState)
                enableEdgeToEdge()
              val  viewModels : NewsViewModels by viewModels()
                // server se data aata hai json format mein use convert krna hota kotlin mein
                setContent {
                        NewsNowTheme {
                                 Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                                     NavApp(viewModels=viewModels)


                }
            }
        }
    }
}
//https://newsapi.org/v2/top-headlines?country=us&category=business&apiKey=b838586cd75b48d9a9e73afa6e5a9958
/**
 *https://newsapi.org/v2/  ==> basse url
 * /top-headlines  ==> end point
 * ?country=us&category=business ==> queries  category of data
 * apiKey=b838586cd75b48d9a9e73afa6e5a9958  ==> api key make request with server to fetch data{ " must be required"}
 *data ko hold krta hai data class  jo b milne wala hai api se
 *
 * step to call l the data
 * 1. data class => ky  data rkhoge us me api se lene k bad========> Article , NewsModel , Source
 * 2. Retrofit ko set krna
 * 3. ki url ko hit krna hai  called services
 * screen set krna hai
 *
 *
 * Multiple threading => means big task ko more than one peopole  m bat do taki kam jldi ho jay
 *
 * Intent => transfer of data  ==> these are of two types
 * 1. Implicit=> app se bhr nikalna ho data ko share krta hai  from one screen se dusre screen p
 * , number ko dial krna, app se bhr aa rhe ho implicit use hoga
 *  2. explicit =>target is your application  app k andr kuch krna  ho , jo be krna ho
 *
 *
 *
 * ROOM DATABASE =>data store hota hai
 * SQL= structural query language ( data used in table  form )
 * SQL Lite is small version of SQL (used in android development  )
 * Google ne Sql lite is packed inside the package called Room (is library in which Sql lite is present )
 * Sql lite kbhi kbhi  kam  ni krta hai pr room database k sath ye prblm nhi hoti hai
 *
 *
 */
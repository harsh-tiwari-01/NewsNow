package com.example.newsnow.screen.nav

import kotlinx.serialization.Serializable
// sealed class => contain same type of data
sealed class Routes {
    @Serializable
    object mainScreenRoutes
    // jab data transfer  krna h to nao data class
    @Serializable
    data class DetailScreenRoute(
        val title: String,
        val description:String ,
        val  imageUrl:String,
        val content :String,
        val url :String
    )

}
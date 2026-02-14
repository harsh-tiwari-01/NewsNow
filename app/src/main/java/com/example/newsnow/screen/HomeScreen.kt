package com.example.newsnow.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.newsnow.screen.nav.Routes

import com.example.newsnow.viewModels.NewsViewModels

@Composable
fun HomeScreen(viewModels: NewsViewModels,navController: NavController) {
    val res = viewModels.res.value?.articles ?: emptyList() // 'res' is a list of articles
    Column {
        LazyColumn {
            items(res) {
                EachCard(title = it.title, imageUrl = it.urlToImage, onClick = {
                    navController.navigate(Routes.DetailScreenRoute(
                       title = it.title
                        , description = it.description,
                        imageUrl = it.urlToImage,
                        content = it.content,
                        url = it.url
                    ))
                })
            }
        }
    }
}

@Composable


fun EachCard(

    onClick:()-> Unit,
    title: String?, // Now nullable
             imageUrl: String?) { // Now nullable
    Card (modifier =Modifier
        .fillMaxWidth()
        .padding(16.dp)
        .clickable(onClick = onClick) ){
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .padding(8.dp)



        ){
            // You already have a null check for imageUrl, which is good!
            if (imageUrl != null) // This check is now even more relevant
            {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = null, // Consider providing a more descriptive content description
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                )
            }else{
                Image(imageVector = Icons.Default.Warning, contentDescription = "Warning: Image not available")
            }
            Spacer(modifier = Modifier.width(8.dp))

            Column ( modifier= Modifier.padding(8.dp)){
                // You already have a null check for title, which is good!
                if( title != null)
                {
                    Text(text=title, fontWeight = FontWeight.Bold)
                }
                else{
                    Text( text = "Title not found") // Corrected typo: "tittle" to "title"
                }
            }
        }
    }
}




/**
 * non null => vairable never be null
 * nullsble => vairable can be null
 */
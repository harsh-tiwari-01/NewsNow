package com.example.newsnow.screen


import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import coil.compose.SubcomposeAsyncImage

@Composable

fun DetailScreen(
    title :String,
    description:String ,
    imageUrl:String,
    content :String,
    url :String
){
    val verticalScrollState= rememberScrollState()
    Column(modifier =Modifier.fillMaxWidth().padding(top=78.dp, start= 34.dp , end = 34.dp) .verticalScroll(
        state=
        verticalScrollState,
        enabled = true
    )) {
        Text(text=title, fontWeight = FontWeight.Bold, fontSize =  25.sp , color=Color.Blue, modifier = Modifier.background(color=Color.Unspecified))
        Spacer(modifier =Modifier.height(64.dp))

        SubcomposeAsyncImage(model=imageUrl, loading = {
            CircularProgressIndicator()

        }, modifier = Modifier.fillMaxWidth().clip(shape= RoundedCornerShape(56.dp))
            ,
            error={
                Text(text="error")
        }, contentDescription = null )

        Spacer(modifier =Modifier.height(44.dp))

        Text(text=description, fontSize =  19.sp, color = Color.DarkGray )
        Text(text=content )
        Spacer( modifier = Modifier.height(12.dp))
        val context = LocalContext.current

        ElevatedButton (
            onClick = {

                //context => current screen ko refer krta hai , (jo bhi kam kr rhe ho vo batayega ) current state btata hai ui ki


                // for implicit intent  ,,,
                 val urlIntent= Intent(Intent.ACTION_VIEW).apply {
                     data = url.toUri()
                 }
                context.startActivity(urlIntent)


            }
        ) {
            Text(text="Read More")
        }



    }


}

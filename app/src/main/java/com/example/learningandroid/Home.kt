package com.example.learningandroid

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learningandroid.ui.theme.BlueoColor

@Composable
fun HomeScreen(){
    Column(modifier = Modifier
    .fillMaxSize()
    .padding(all= 2.dp,)
    .background(Color.White),
    verticalArrangement = Arrangement.Top,
    horizontalAlignment = Alignment.Start) {
        Text(text = "Logo", color = BlueoColor, fontSize = 40.sp,
            fontFamily = FontFamily.Monospace, modifier = Modifier.fillMaxWidth().padding(horizontal = 2.dp,vertical = 24.dp),
            textAlign = TextAlign.Center)

        Box(modifier = Modifier.padding(horizontal = 2.dp, vertical = 18.dp))

        Text(text = "Login to your account", color = Color.Gray, fontSize = 16.sp,
            fontFamily = FontFamily.Monospace, modifier = Modifier.padding(horizontal = 2.dp, vertical = 18.dp))


    }

       }



@Preview
@Composable
fun HomeScreenPreview(){
    HomeScreen()
}
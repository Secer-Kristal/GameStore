package com.example.gamestore.screens

import android.graphics.Paint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.font.FontFamily

@Composable
fun HomeScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF15151D))
            .padding(20.dp)
    ) {

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center

        ){
            Text(
                text = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(color = Color.White)
                    ) {
                        append("Game")
                    }

                    withStyle(
                        style = SpanStyle(color = Color(0xFF9B72F2))
                    ) {
                        append("Store")
                    }
                },
                fontSize = 34.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.SansSerif,
                letterSpacing = 1.5.sp
            )
        }

        Spacer(modifier = Modifier.height(15.dp))

        HorizontalDivider(
            thickness = 1.dp,
            color = Color(0xFF9B72F2)
        )

        Spacer(modifier = Modifier.height(25.dp))

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Welcome back!",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Discover your next favorite game.",
            fontSize = 14.sp,
            color = Color.LightGray
        )
    }
}
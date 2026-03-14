package com.diana.newsapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

// ── Card MORADA para el carrusel ──────────────────────────
@Composable
fun NewsCardFeatured(news: News, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .height(170.dp)
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF7B2FF7), Color(0xFF9C6FFF))
                )
            )
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = news.title,
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 20.sp,
                maxLines = 4
            )
            Text(
                text = news.date,
                color = Color(0xCCFFFFFF),
                fontSize = 11.sp
            )
        }
    }
}

@Composable
fun NewsCard(news: News, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
    ) {
        // Imagen arriba
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
        ) {
            AsyncImage(
                model = news.imageUrl,
                contentDescription = news.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }

        // Texto abajo en fondo blanco
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFF5F5F5))
                .padding(horizontal = 8.dp, vertical = 6.dp)
        ) {
            Text(
                text = news.title,
                color = Color.Black,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                lineHeight = 16.sp,
                maxLines = 3
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = news.date,
                color = Color.Gray,
                fontSize = 9.sp
            )
        }
    }
}
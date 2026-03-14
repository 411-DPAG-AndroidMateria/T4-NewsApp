package com.diana.newsapp
data class News(
    val id: Int,
    val title: String,
    val category: String,
    val date: String,
    val imageUrl: String,
    val source: String = ""
)

val sampleNewsList = listOf(
    News(
        id = 1,
        title = "El presidente de EE.UU. no muestra signos de arrepentimiento...",
        category = "Política",
        date = "febrero 08 · 2024",
        imageUrl = "https://images.unsplash.com/photo-1541872703-74c5e44368f9?w=600"
    ),
    News(
        id = 2,
        title = "Bañarse en la piscina del desierto de Cleopatra",
        category = "Viajes",
        date = "febrero 10 · 2024",
        imageUrl = "https://images.unsplash.com/photo-1539037116277-4db20889f2d4?w=600"
    ),
    News(
        id = 3,
        title = "Gigantes tecnológicos",
        category = "Tecnología",
        date = "febrero 11 · 2024",
        imageUrl = "https://images.unsplash.com/photo-1677442135703-1787eea5ce01?w=400"
    ),
    News(
        id = 4,
        title = "El rover de Marte envía imágenes sorprendentes",
        category = "Ciencia",
        date = "febrero 12 · 2024",
        imageUrl = "https://images.unsplash.com/photo-1614728894747-a83421e2b9c9?w=400"
    ),
    News(
        id = 5,
        title = "Récord mundial en los Juegos Olímpicos 2024",
        category = "Deportes",
        date = "febrero 13 · 2024",
        imageUrl = "https://images.unsplash.com/photo-1461896836934-ffe607ba8211?w=400"
    ),
    News(
        id = 6,
        title = "Nueva vacuna contra el dengue aprobada",
        category = "Salud",
        date = "febrero 14 · 2024",
        imageUrl = "https://images.unsplash.com/photo-1584036561566-baf8f5f1b144?w=400"
    ),
)
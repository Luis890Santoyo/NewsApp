package com.example.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.newsapp.ui.theme.NewsAppTheme

data class News(
    val title: String,
    val date: String,
    val imageUrl: String? = null,
    val color: Color = Color(0xFF635BFF) // Purple color from the image
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NewsScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun NewsScreen(modifier: Modifier = Modifier) {
    var searchText by remember { mutableStateOf("") }

    val latestNews = listOf(
        News(
            "El presidente de EE.UU. no muestra signos de arrepentimiento...",
            "febrero 08 - 2024"
        ),
        News(
            "Bañarse en la piscina del desierto de Cleopatra",
            "febrero 10 - 2024"
        )
    )

    val worldNews = listOf(
        News(
            "El presidente de EE.UU. no muestra signos de arrepentimiento...",
            "febrero 08 - 2024",
            "https://tse2.mm.bing.net/th/id/OIP.qht8lHe0nna91DutYGrsWwHaE8?rs=1&pid=ImgDetMain&o=7&rm=3"
        ),
        News(
            "Bañarse en la piscina del desierto de Cleopatra",
            "febrero 10 - 2024",
            "https://static.wikia.nocookie.net/amor-de-otro-mundo/images/b/b0/Cleopatra.png/revision/latest/thumbnail/width/360/height/360?cb=20221211124811&path-prefix=es"
        ),
        News(
            "Gigantes tecnológicos",
            "febrero 12 - 2024",
            "https://tse4.mm.bing.net/th/id/OIP.eCIq0HJR8lyTgz0WhgS44AHaEK?rs=1&pid=ImgDetMain&o=7&rm=3"
        ),
        News(
            "El rover de Marte envía",
            "febrero 14 - 2024",
            "https://tse2.mm.bing.net/th/id/OIP.XpiYZ_WC9LkR0JsXUoTOLAHaEK?rs=1&pid=ImgDetMain&o=7&rm=3"
        )
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .background(Color.White)
    ) {
        // 1. TopBar with Search
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column {
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Buscar", color = Color.Gray) },
                    leadingIcon = {
                        Icon(Icons.Default.Home, contentDescription = null)
                    },
                    shape = RoundedCornerShape(24.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF635BFF),
                        unfocusedBorderColor = Color.LightGray
                    )
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        // 2. Row with three tabs
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center, // Adjusted to match your centering request
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Noticias",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Box(
                        modifier = Modifier
                            .width(40.dp)
                            .height(3.dp)
                            .background(Color(0xFF635BFF))
                    )
                }
                Spacer(modifier = Modifier.width(24.dp))
                Text(
                    text = "Eventos",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.LightGray
                )
                Spacer(modifier = Modifier.width(24.dp))
                Text(
                    text = "Clima",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.LightGray
                )
            }
        }

        // 3. Últimas noticias
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column {
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Ultimas noticias",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(bottom = 8.dp)
                ) {
                    items(latestNews) { news ->
                        LatestNewsCard(news)
                    }
                }
            }
        }

        // 4. Alrededor del mundo title
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Alrededor del mundo",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
        }

        // World News Items (Grid)
        items(worldNews) { news ->
            NewsCard(news = news)
        }
        
        item(span = { GridItemSpan(maxLineSpan) }) {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun LatestNewsCard(news: News) {
    Box(
        modifier = Modifier
            .width(200.dp)
            .height(200.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(news.color)
            .padding(20.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Text(
                text = news.title,
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 24.sp,
                maxLines = 4
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = news.date,
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun NewsCard(news: News) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.9f)
            .clip(RoundedCornerShape(24.dp))
            .background(Color.LightGray)
    ) {
        AsyncImage(
            model = news.imageUrl,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(8.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFFD9D9D9).copy(alpha = 0.9f))
                .padding(12.dp)
        ) {
            Text(
                text = news.title,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                maxLines = 3
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NewsScreenPreview() {
    NewsAppTheme {
        NewsScreen()
    }
}

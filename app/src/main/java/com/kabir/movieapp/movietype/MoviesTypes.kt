package com.kabir.movieapp.movietype

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.kabir.movieapp.data.model.Movies
import com.kabir.movieapp.utils.Constants
import java.util.Locale

@Composable
fun MoviesTypes(navController: NavHostController, popularMovies: Movies, movieType: String) {

    Spacer(modifier = Modifier.height(12.dp))
    Text(
        text = movieType,
        fontSize = 25.sp,
        fontWeight = FontWeight.Bold
    )
    Spacer(modifier = Modifier.height(12.dp))
    LazyRow(
        modifier = Modifier.fillMaxWidth()
    ) {
        items(popularMovies.results.size) { it ->
            val popularMovieInfo = popularMovies.results[it]
            val movieDetails = popularMovieInfo.id
            Card(
                modifier = Modifier
                    .width(200.dp)
                    .height(350.dp)
                    .padding(5.dp)
                    .clickable{
                        navController.navigate(route = "Details?id=${movieDetails}")
                    },
                elevation = CardDefaults.cardElevation(8.dp),

            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        AsyncImage(
                            modifier = Modifier.fillMaxSize(),
                            model = "${Constants.IMAGE_BASE_URL}${popularMovieInfo.poster_path}",
                            contentDescription = "Movie Image",
                            contentScale = ContentScale.Crop
                        )
                        Surface(
                            color = Color.Black.copy(0.6f),
                            shape = RoundedCornerShape(bottomStart = 8.dp),
                            modifier = Modifier.align(Alignment.TopEnd)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(6.dp, 4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = null,
                                    tint = Color.Yellow,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = String.format(
                                        Locale.ROOT,
                                        "%.1f",
                                        popularMovieInfo.vote_average
                                    ),
                                    color = Color.White,
                                    style = MaterialTheme.typography.labelSmall
                                )


                            }
                        }
                    }
                    Text(
                        popularMovieInfo.title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,

                        )
                    Text(
                        text = popularMovieInfo.release_date.take(4),
                        fontSize = 14.sp,
                        color = Color.LightGray
                    )

                }

            }
        }
    }

}
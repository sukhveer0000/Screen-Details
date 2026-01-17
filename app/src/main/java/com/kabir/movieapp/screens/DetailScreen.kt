package com.kabir.movieapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.kabir.movieapp.data.model.Result
import com.kabir.movieapp.utils.Constants
import com.kabir.movieapp.viewModel.DetailsScreenViewModel
import com.kabir.movieapp.viewModel.MovieViewModel

@Composable
fun DetailsScreen(id: Int) {
    Surface(modifier = Modifier.fillMaxSize()) {
        val movieViewModel = viewModel<DetailsScreenViewModel>()
        movieViewModel.id = id
        movieViewModel.loadMovieDetails()
        val details = movieViewModel.state5

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            BackgroundPoster(details)
            ForegroundLayer(details)
        }

    }
}

@Composable
fun ForegroundLayer(details: Result) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        ForegroundPoster(details)
        Text(
            text = details.title,
            lineHeight = 40.sp,
            fontSize = 38.sp,
            color = Color.White,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Rating(details)
        TextBuilder(icon = Icons.Filled.Info, "Summary", details.overview)
    }
}

@Composable
fun ForegroundPoster(details: Result) {
    Box(
        modifier = Modifier
            .width(250.dp)
            .wrapContentHeight()
            .padding(top = 80.dp)
            .clip(RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.TopCenter
    )
    {
        AsyncImage(
            modifier = Modifier.fillMaxWidth(),
            contentDescription = "Foreground Image",
            model = Constants.IMAGE_BASE_URL + details.poster_path
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .width(250.dp)
                .background(
                    brush = Brush.verticalGradient(
                        listOf(
                            Color.Transparent,
                            Color.Transparent,
                            Color(0xB91A1B1B)
                        )
                    ),
                    shape = RoundedCornerShape(16.dp)
                )
        )

    }
}

@Composable
fun DetailsRow(icon: ImageVector, text: String) {
    Icon(
        imageVector = icon,
        tint = Color.White,
        contentDescription = null,
        modifier = Modifier.size(16.dp)
    )
    Spacer(modifier = Modifier.width(4.dp))
    Text(
        text = text,
        color = Color.White,
        fontSize = 14.sp
    )
}

@Composable
fun Rating(details: Result) {
    Row(
        modifier = Modifier
            .wrapContentWidth(),
        verticalAlignment = Alignment.CenterVertically,
//        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        DetailsRow(Icons.Filled.Star, text = String.format("%.1f", details.vote_average))
        Spacer(modifier = Modifier.width(25.dp))
        DetailsRow(Icons.Filled.AccessTime, "132 mins")
        Spacer(modifier = Modifier.width(25.dp))
        DetailsRow(Icons.Filled.DateRange, details.release_date)
    }
}

@Composable
fun TextBuilder(icon: ImageVector, title: String, summary: String) {
    Column(modifier = Modifier.wrapContentSize().padding(horizontal = 10.dp)
        ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically) {
            Icon(imageVector = icon, contentDescription = null)
            Text(
                text = title,
                modifier = Modifier.padding(start = 10.dp),
                fontSize = 18.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
        Text(text = summary, modifier = Modifier.padding(vertical = 10.dp), color = Color.LightGray)

    }

}

@Composable
fun BackgroundPoster(details: Result) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(16.dp))
    )
    {
        AsyncImage(
            model = Constants.IMAGE_BASE_URL + details.backdrop_path,
            contentDescription = "Background Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .alpha(0.6f)
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    brush = Brush.verticalGradient(
                        listOf(Color.Transparent, Color.DarkGray)
                    ), shape = RoundedCornerShape(16.dp)
                )
        )

    }
}

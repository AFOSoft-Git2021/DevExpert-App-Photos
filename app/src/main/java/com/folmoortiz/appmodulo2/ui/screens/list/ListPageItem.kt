package com.folmoortiz.appmodulo2.ui.screens.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.folmoortiz.appmodulo2.data.model.Photo

@Composable
fun ListPageItem(photo: Photo, clickPhoto: () -> Unit) {

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        AsyncImage(
            model = photo.download_url,
            contentDescription = photo.author,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .clickable(
                    onClick = clickPhoto
                )
        )

        Text(text = photo.author)

        Spacer(modifier = Modifier.height(16.dp))
    }
}
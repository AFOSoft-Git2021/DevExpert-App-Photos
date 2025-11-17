package com.folmoortiz.appmodulo2.ui.screens.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeGestures
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.folmoortiz.appmodulo2.ui.navigation.TopAppBar
import com.folmoortiz.appmodulo2.ui.screens.list.ListPageVM
import com.folmoortiz.appmodulo2.ui.theme.Appmodulo2Theme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailPage(listPageVM: ListPageVM, backToList: () -> Unit) {

    val photoSelected by listPageVM.photoSelected.collectAsStateWithLifecycle()

    photoSelected?.let {
        Appmodulo2Theme {
            Scaffold(
                contentWindowInsets = WindowInsets.safeGestures,
                modifier = Modifier.fillMaxSize(),
                topBar = { TopAppBar("Photo Detail") { backToList() } }
            ) { innerPadding ->

                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize()
                ) {
                    AsyncImage(
                        model = photoSelected?.download_url,
                        contentDescription = photoSelected?.author,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                    )

                    Text(
                        text = "Photo by: ${photoSelected?.author ?: ""}",
                        modifier = Modifier
                            .padding(top = 16.dp)
                            .fillMaxWidth()
                    )
                }
            }
        }
    }
}
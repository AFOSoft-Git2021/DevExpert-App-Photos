package com.folmoortiz.appmodulo2.ui.screens.list

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeGestures
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.folmoortiz.appmodulo2.ui.navigation.TopAppBar
import com.folmoortiz.appmodulo2.ui.theme.Appmodulo2Theme

@Composable
fun ListPage(listPageVM: ListPageVM, navigateDetail: () -> Unit) {

    val listPhoto by listPageVM.listPhoto.collectAsStateWithLifecycle()

    Appmodulo2Theme {
        Scaffold(
            contentWindowInsets = WindowInsets.safeGestures,
            modifier = Modifier.fillMaxSize(),
            topBar = { TopAppBar("Photo Gallery", false) {} }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                itemsIndexed(
                    items = listPhoto,
                    key = { _, photo -> photo.id }
                ) { index, photo ->
                    ListPageItem(photo) {
                        listPageVM.setPhotoSelected(index)
                        navigateDetail()
                    }
                }
            }
        }
    }
}
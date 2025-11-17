package com.folmoortiz.appmodulo2.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Photo(
    val id: String,
    val author: String,
    val width: Int,
    val height: Int,
    val url: String,
    val download_url: String,
)

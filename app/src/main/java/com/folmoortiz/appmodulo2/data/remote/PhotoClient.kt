package com.folmoortiz.appmodulo2.data.remote

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create

object PhotoClient {

    private val okHttpClient: OkHttpClient = OkHttpClient
        .Builder()
        .build()

    val instance = Retrofit
        .Builder()
        .baseUrl("https://picsum.photos/v2/")
        .client(okHttpClient)
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
        .build()
        .create<PhotoService>()
}


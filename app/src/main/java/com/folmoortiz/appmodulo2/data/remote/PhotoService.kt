package com.folmoortiz.appmodulo2.data.remote

import com.folmoortiz.appmodulo2.data.model.Photo
import retrofit2.http.GET

interface PhotoService {

    @GET("https://picsum.photos/v2/list?page=2&limit=100")
    suspend fun getPhotos(): List<Photo>

}
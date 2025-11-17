package com.folmoortiz.appmodulo2.data.repository

import com.folmoortiz.appmodulo2.data.model.Photo
import com.folmoortiz.appmodulo2.data.remote.PhotoClient

class PhotoRepository {

    suspend fun fetchPhotos(): List<Photo> = PhotoClient.instance.getPhotos()

}
package com.folmoortiz.appmodulo2.ui.screens.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.folmoortiz.appmodulo2.data.model.Photo
import com.folmoortiz.appmodulo2.data.repository.PhotoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class ListPageVM : ViewModel() {

    val photoRepository: PhotoRepository = PhotoRepository()
    var listPhoto = MutableStateFlow(emptyList<Photo>())

    init {
        viewModelScope.launch {
            listPhoto.value = photoRepository.fetchPhotos()
        }
    }

    private val _photoSelected = MutableStateFlow<Photo?>(null)
    val photoSelected: MutableStateFlow<Photo?> = _photoSelected
    fun setPhotoSelected(index: Int) {
        _photoSelected.value = listPhoto.value[index]
    }
}
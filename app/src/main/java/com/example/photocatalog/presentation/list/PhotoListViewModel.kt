package com.example.photocatalog.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.photocatalog.data.remote.RetrofitInstance
import com.example.photocatalog.data.repository.PhotoRepositoryImpl
import com.example.photocatalog.domain.model.Photo
import com.example.photocatalog.domain.usecase.GetPhotosUseCase
import com.example.photocatalog.presentation.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PhotoListViewModel : ViewModel() {

    private val repository = PhotoRepositoryImpl(RetrofitInstance.api)
    private val getPhotosUseCase = GetPhotosUseCase(repository)

    private val _state = MutableStateFlow<UiState<List<Photo>>>(UiState.Loading)
    val state: StateFlow<UiState<List<Photo>>> = _state

    init {
        loadPhotos()
    }

    fun loadPhotos() {
        viewModelScope.launch {
            _state.value = UiState.Loading

            try {
                val photos = getPhotosUseCase()
                _state.value = UiState.Success(photos)
            } catch (e: Exception) {
                _state.value = UiState.Error(
                    e.message ?: "Не удалось загрузить фотографии"
                )
            }
        }
    }
}
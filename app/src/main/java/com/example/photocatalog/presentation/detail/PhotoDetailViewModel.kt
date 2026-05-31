package com.example.photocatalog.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.photocatalog.data.remote.RetrofitInstance
import com.example.photocatalog.data.repository.PhotoRepositoryImpl
import com.example.photocatalog.domain.model.Photo
import com.example.photocatalog.domain.usecase.GetPhotoByIdUseCase
import com.example.photocatalog.presentation.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PhotoDetailViewModel : ViewModel() {

    private val repository = PhotoRepositoryImpl(RetrofitInstance.api)
    private val getPhotoByIdUseCase = GetPhotoByIdUseCase(repository)

    private val _state = MutableStateFlow<UiState<Photo>>(UiState.Loading)
    val state: StateFlow<UiState<Photo>> = _state

    fun loadPhoto(id: String) {
        viewModelScope.launch {
            _state.value = UiState.Loading

            try {
                val photo = getPhotoByIdUseCase(id)
                _state.value = UiState.Success(photo)
            } catch (e: Exception) {
                _state.value = UiState.Error(
                    e.message ?: "Не удалось загрузить фотографию"
                )
            }
        }
    }
}
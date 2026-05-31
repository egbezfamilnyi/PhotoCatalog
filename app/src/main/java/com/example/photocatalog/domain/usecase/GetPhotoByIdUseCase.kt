package com.example.photocatalog.domain.usecase

import com.example.photocatalog.domain.model.Photo
import com.example.photocatalog.domain.repository.PhotoRepository

class GetPhotoByIdUseCase(
    private val repository: PhotoRepository
) {
    suspend operator fun invoke(id: String): Photo {
        return repository.getPhotoById(id)
    }
}
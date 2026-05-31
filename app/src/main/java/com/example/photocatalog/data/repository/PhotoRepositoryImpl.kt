package com.example.photocatalog.data.repository

import com.example.photocatalog.data.mapper.toPhoto
import com.example.photocatalog.data.remote.PicsumApi
import com.example.photocatalog.domain.model.Photo
import com.example.photocatalog.domain.repository.PhotoRepository

class PhotoRepositoryImpl(
    private val api: PicsumApi
) : PhotoRepository {

    override suspend fun getPhotos(): List<Photo> {
        return api.getPhotos().map { it.toPhoto() }
    }

    override suspend fun getPhotoById(id: String): Photo {
        return api.getPhotos()
            .map { it.toPhoto() }
            .first { it.id == id }
    }
}
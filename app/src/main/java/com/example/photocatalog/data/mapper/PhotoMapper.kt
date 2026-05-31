package com.example.photocatalog.data.mapper

import com.example.photocatalog.data.remote.dto.PhotoDto
import com.example.photocatalog.domain.model.Photo

fun PhotoDto.toPhoto(): Photo {
    return Photo(
        id = id,
        author = author,
        width = width,
        height = height,
        url = url,
        downloadUrl = downloadUrl,
        thumbnailUrl = "https://picsum.photos/id/$id/300/300"
    )
}
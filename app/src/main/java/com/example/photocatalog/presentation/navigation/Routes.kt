package com.example.photocatalog.presentation.navigation

object Routes {
    const val PHOTO_LIST = "photo_list"
    const val PHOTO_DETAIL = "photo_detail"
    const val PHOTO_ID = "photoId"

    fun photoDetailRoute(photoId: String): String {
        return "$PHOTO_DETAIL/$photoId"
    }
}
package com.example.photocatalog.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.photocatalog.presentation.detail.PhotoDetailScreen
import com.example.photocatalog.presentation.list.PhotoListScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.PHOTO_LIST
    ) {
        composable(Routes.PHOTO_LIST) {
            PhotoListScreen(
                onPhotoClick = { photoId ->
                    navController.navigate(Routes.photoDetailRoute(photoId))
                }
            )
        }

        composable(
            route = "${Routes.PHOTO_DETAIL}/{${Routes.PHOTO_ID}}",
            arguments = listOf(
                navArgument(Routes.PHOTO_ID) {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val photoId = backStackEntry.arguments?.getString(Routes.PHOTO_ID) ?: ""

            PhotoDetailScreen(
                photoId = photoId,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
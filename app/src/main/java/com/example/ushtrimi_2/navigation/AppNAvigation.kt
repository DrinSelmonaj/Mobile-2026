package com.example.ushtrimi_2.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ushtrimi_2.LoginRoute
import com.example.ushtrimi_2.SignUpRoute
import com.example.ushtrimi_2.home.contacts.HomeScreen
import com.example.ushtrimi_2.home.gallery.FullScreenGalleryItem
import com.example.ushtrimi_2.home.gallery.GalleryScreen

@Composable
fun AppNavigation() {
    val navigationController = rememberNavController()

    NavHost(
        navController = navigationController,
        startDestination = Routes.LOGIN,
    ) {
        composable(Routes.LOGIN) {
            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                LoginRoute(
                    innerPadding = innerPadding,
                    onLoginSuccessfully = {
                        navigationController.navigate(Routes.HOME) {
                            popUpTo(Routes.LOGIN) {
                                inclusive = true
                            }
                        }
                    },
                    onSignUpClick = { navigationController.navigate(Routes.SIGN_UP) }
                )
            }
        }
        composable(Routes.SIGN_UP) {
            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                SignUpRoute(
                    innerPadding = innerPadding,
                    onBack = { navigationController.popBackStack() }
                )
            }
        }
        composable(Routes.HOME) {
            HomeScreen(
                onContactClicked = { contactId ->
                    navigationController.navigate(Routes.navigateToGalleryWithContactId(contactId))
                }
            )
        }

        composable(
            route = Routes.GALLERY,
            arguments = listOf(
                navArgument(Routes.CONTACT_ID) { type = NavType.StringType }
            )
        ) { navBackStackEntry ->

            val contactId = navBackStackEntry.arguments?.getString(Routes.CONTACT_ID) ?: ""

            GalleryScreen(
                contactId,
                onGalleryItemClicked = { galleryItemId ->
                    navigationController.navigate("galleryItem/$galleryItemId")
                },
                onBack = {
                    navigationController.popBackStack()
                }
            )
        }

        composable(
            route = "galleryItem/{galleryItemId}",
            arguments = listOf(
                navArgument("galleryItemId") { type = NavType.IntType }
            )
        ) { navBackStackEntry ->
            val galleryItemID = navBackStackEntry.arguments?.getInt("galleryItemId") ?: -1
            FullScreenGalleryItem(
                drawableId = galleryItemID
            ) {
                navigationController.popBackStack()
            }
        }
    }
}

object Routes {
    const val LOGIN = "login"
    const val SIGN_UP = "sign_up"
    const val HOME = "home"

    const val GALLERY_ROUTE = "gallery"
    const val CONTACT_ID = "contactId"
    const val GALLERY = "$GALLERY_ROUTE/{$CONTACT_ID}"
    // other screen routes

    fun navigateToGalleryWithContactId(contactId: String): String {
        return "$GALLERY_ROUTE/$contactId"
    }
}

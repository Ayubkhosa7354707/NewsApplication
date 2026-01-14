package com.ayub.khosa.newsapplication.utils
sealed class Screen(val rout: String){
    object HomeScreen : Screen("home")
    object DetailsScreen : Screen("details")
}

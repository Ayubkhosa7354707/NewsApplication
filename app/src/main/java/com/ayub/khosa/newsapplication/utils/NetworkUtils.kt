package com.ayub.khosa.newsapplication.utils

import android.content.Context
import android.content.Context.CONNECTIVITY_SERVICE
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

fun checkWifiConnection(context: Context): Boolean {
    val connectivityManager =
        context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
    connectivityManager?.let { manager ->
        val network = manager.activeNetwork
        val capabilities = manager.getNetworkCapabilities(network)
        return capabilities?.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ?: false
    }
    return false
}

fun isNetworkAvailable(context: Context): Boolean {
    val connectivityManager = context
        .getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager
    val networkCapabilities = connectivityManager
        .getNetworkCapabilities(connectivityManager.activeNetwork)
    return networkCapabilities != null &&
            networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
}

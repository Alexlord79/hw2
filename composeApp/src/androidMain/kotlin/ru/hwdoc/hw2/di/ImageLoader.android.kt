package ru.hwdoc.hw2.di

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import coil3.ImageLoader
import coil3.PlatformContext
import coil3.network.okhttp.OkHttpNetworkFetcherFactory
import coil3.request.crossfade

@Composable
actual fun getImageLoader(context: PlatformContext): ImageLoader {
    val androidContext = context as Context
    return remember(androidContext) {
        ImageLoader.Builder(androidContext)
            .components {
                add(OkHttpNetworkFetcherFactory())
            }
            .crossfade(true)
            .build()
    }
}
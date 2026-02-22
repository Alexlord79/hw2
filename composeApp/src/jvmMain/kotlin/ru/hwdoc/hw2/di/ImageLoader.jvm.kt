package ru.hwdoc.hw2.di

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import coil3.ImageLoader
import coil3.PlatformContext
import coil3.network.ktor3.KtorNetworkFetcherFactory
import coil3.request.crossfade
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp

@Composable
actual fun getImageLoader(context: PlatformContext): ImageLoader {
    return remember(context) {
        val client = HttpClient(OkHttp)

        ImageLoader.Builder(context)
            .components {
                add(KtorNetworkFetcherFactory(httpClient = client))
            }
            .crossfade(true)
            .build()
    }
}
package ru.hwdoc.hw2.di

import androidx.compose.runtime.Composable
import coil3.ImageLoader
import coil3.PlatformContext

@Composable
expect fun getImageLoader(context: PlatformContext): ImageLoader
package com.ash.travelmate

import androidx.compose.ui.window.ComposeUIViewController
import com.ash.travelmate.di.appModule
import org.koin.core.context.startKoin

fun MainViewController() = ComposeUIViewController (configure = {
    startKoin { appModule }
}){App() }
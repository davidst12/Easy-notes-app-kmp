package com.easyappsdevelopment.easynoteskmp

import androidx.compose.ui.window.ComposeUIViewController
import com.easyappsdevelopment.easynoteskmp.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    App()
}

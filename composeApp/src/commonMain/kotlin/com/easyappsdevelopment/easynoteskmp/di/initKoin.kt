package com.easyappsdevelopment.easynoteskmp.di

import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        //modules(sharedModule, platformModule)
        modules(sharedModule)
    }
}
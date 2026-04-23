package com.easyappsdevelopment.easynoteskmp

import android.app.Application
import com.easyappsdevelopment.easynoteskmp.di.initKoin
import org.koin.android.ext.koin.androidContext

class EasyNotesApplication: Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@EasyNotesApplication)
        }
    }
}

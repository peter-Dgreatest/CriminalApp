package com.example.facialdectection.di

import com.example.facialdectection.CameraViewModel
import org.koin.dsl.module

val presentationModule = module {
    factory {
        CameraViewModel()
    }
}

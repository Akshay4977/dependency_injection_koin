package com.example.dependency_injection_koin

import org.koin.dsl.module

val activityModule  = module {
    scope<MainActivity> {
        scoped { "hello" }
    }
}
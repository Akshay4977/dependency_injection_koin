package com.example.dependency_injection_koin

import android.util.Log
import androidx.lifecycle.ViewModel

class MainViewModel(
    private val repository: MainRepository
) : ViewModel() {

    fun doWork() {
        Log.e("inside","do work")
        repository.doNetworkCall()
    }
}
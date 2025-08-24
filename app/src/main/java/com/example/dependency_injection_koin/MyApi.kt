package com.example.dependency_injection_koin

import retrofit2.http.GET

interface MyApi {

    @GET("my/endpoint")
    fun callApi()

}
package com.example.dependency_injection_koin

class MainRepositoryImpl(
    private val api: MyApi
) : MainRepository {
    override fun doNetworkCall() : String{
        //api.callApi()
        return "api"
    }
}
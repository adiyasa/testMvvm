package com.example.myapplication.network

import com.example.myapplication.model.User
import retrofit2.http.GET
import retrofit2.Response

interface ApiServices {
    @GET("users")
    suspend fun getUsers(): Response<List<User>>
}
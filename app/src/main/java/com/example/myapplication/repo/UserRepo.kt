package com.example.myapplication.repo

import android.util.Log
import com.example.myapplication.model.User
import com.example.myapplication.network.RetrofitClient

class UserRepo {
    private val api = RetrofitClient.apiServices

    suspend fun getUsers(): List<User>?{
        val response = api.getUsers()
        return if (response.isSuccessful){
            response.body()
        } else null
    }
}
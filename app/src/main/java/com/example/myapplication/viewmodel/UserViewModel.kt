package com.example.myapplication.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.User
import com.example.myapplication.repo.UserRepo
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {
    private val userRepo = UserRepo()
    private val _users = MutableLiveData<List<User>>()
    val user : LiveData<List<User>> get() = _users

    private val _error = MutableLiveData<String>()
    val error : LiveData<String> get() = _error

    private val _loading = MutableLiveData<Boolean>()
    val loading : LiveData<Boolean> = _loading

    fun fetchUsers(){
        viewModelScope.launch {
            _loading.value= true
            try { 
                val userList = userRepo.getUsers()
                if(userList != null){
                    _users.value = userList
                }
                else{
                    _error.value = "body is empty"
                }
            }catch (e:Exception){
                _error.value = e.message
            }finally {
                _loading.value = false
            }
        }
    }

}
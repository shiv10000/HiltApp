package com.example.hiltapp.ui.theme

import android.util.Log
import javax.inject.Inject


const val TAG = "Mycode"


interface UserRepository{
    fun saveUser(email : String, password : String)
}
class SqlRepository @Inject constructor() : UserRepository {

   override fun saveUser(email : String, password : String) {

        Log. d(TAG,  "User Saved in DB")

    }
}
class FirebaseRepository  : UserRepository {

    override fun saveUser(email : String, password : String) {

        Log. d(TAG,  "User Saved in DB")

    }
}
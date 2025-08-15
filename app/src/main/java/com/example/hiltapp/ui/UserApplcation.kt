package com.example.hiltapp.ui

import android.app.Application
import com.example.hiltapp.ui.theme.UserRepository
import dagger.hilt.android.HiltAndroidApp
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject

@HiltAndroidApp
class UserApplcation : Application() {
    @Inject
    lateinit var userRepo : UserRepository
    override fun onCreate() {
        super.onCreate()
        userRepo.saveUser("test","test")

    }
}
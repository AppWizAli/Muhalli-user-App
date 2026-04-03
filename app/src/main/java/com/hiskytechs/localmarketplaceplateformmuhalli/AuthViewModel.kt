package com.hiskytechs.localmarketplaceplateformmuhalli.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class AuthViewModel : ViewModel() {
    private val _verificationPhone = MutableLiveData("+1 (555) 123-4567")
    val verificationPhone: LiveData<String> = _verificationPhone
}

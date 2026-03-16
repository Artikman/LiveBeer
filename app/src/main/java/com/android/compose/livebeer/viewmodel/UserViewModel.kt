package com.android.compose.livebeer.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class UserViewModel : ViewModel() {
    var phoneNumber by mutableStateOf("")
    var userName by mutableStateOf("Артём")
    var birthDate by mutableStateOf("")
    var isAgreed by mutableStateOf(false)
    var smsNotifications by mutableStateOf(true)
    var tempPhoneNumber by mutableStateOf("")
}
package com.example.AppScout.ui.achievements

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class AchievementsViewModel : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "This is achievements Fragment"
    }
    val text: LiveData<String> = _text

    // You can add more data and logic here as needed
    // For example, you could load achievement data from a database or API
} 
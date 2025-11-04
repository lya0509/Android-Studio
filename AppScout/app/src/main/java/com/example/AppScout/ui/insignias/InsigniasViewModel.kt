package com.example.AppScout.ui.insignias

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class InsigniasViewModel : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "este es el fragmento de insignias"
    }
    val text: LiveData<String> = _text
}
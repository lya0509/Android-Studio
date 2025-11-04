package com.example.AppScout.ui.CentroActividades

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CentaViewModel : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "Centro de actividad Fragment"
    }
    val text: LiveData<String> = _text
}
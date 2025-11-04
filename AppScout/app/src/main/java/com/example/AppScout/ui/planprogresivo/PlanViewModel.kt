package com.example.AppScout.ui.planprogresivo

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class PlanViewModel : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "This is slideshow Fragment"
    }
    val text: LiveData<String> = _text

    private val _progresoPrecursor = MutableLiveData<Int>().apply { value = 0 }
    val progresoPrecursor: LiveData<Int> = _progresoPrecursor

    private val _progresoExpedicionario = MutableLiveData<Int>().apply { value = 0 }
    val progresoExpedicionario: LiveData<Int> = _progresoExpedicionario

    private val _progresoDescubridor = MutableLiveData<Int>().apply { value = 0 }
    val progresoDescubridor: LiveData<Int> = _progresoDescubridor

    private val _progresoFundador = MutableLiveData<Int>().apply { value = 0 }
    val progresoFundador: LiveData<Int> = _progresoFundador

    private val _progresoRoverCiudadano = MutableLiveData<Int>().apply { value = 0 }
    val progresoRoverCiudadano: LiveData<Int> = _progresoRoverCiudadano

    // Métodos para actualizar el progreso
    fun setProgresoPrecursor(valor: Int) { _progresoPrecursor.value = valor }
    fun setProgresoExpedicionario(valor: Int) { _progresoExpedicionario.value = valor }
    fun setProgresoDescubridor(valor: Int) { _progresoDescubridor.value = valor }
    fun setProgresoFundador(valor: Int) { _progresoFundador.value = valor }
    fun setProgresoRoverCiudadano(valor: Int) { _progresoRoverCiudadano.value = valor }
}
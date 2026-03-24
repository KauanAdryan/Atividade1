package com.senac.atividade.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.text.SimpleDateFormat
import java.util.*

class MainViewModel : ViewModel() {

    private val _data = MutableStateFlow(Date())
    val data: StateFlow<Date> = _data

    fun atualizarData(novaData: Date) {
        _data.value = novaData
    }

    fun atualizarHora(hora: Int, minuto: Int) {
        val cal = Calendar.getInstance()
        cal.time = _data.value
        cal.set(Calendar.HOUR_OF_DAY, hora)
        cal.set(Calendar.MINUTE, minuto)
        _data.value = cal.time
    }

    fun dataFormatada(): String {
        return SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(_data.value)
    }

    fun horaFormatada(): String {
        return SimpleDateFormat("HH:mm", Locale.getDefault()).format(_data.value)
    }
}
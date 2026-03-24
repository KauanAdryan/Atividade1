package com.senac.atividade.uiLocal

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.material3.*
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.senac.atividade.viewmodel.MainViewModel
import java.util.*

@Composable
fun TelaPrincipal(vm: MainViewModel = viewModel()) {

    val context = LocalContext.current
    val data by vm.data.collectAsState()

    val calendar = Calendar.getInstance()
    calendar.time = data

    Column {

        Text("Data: ${vm.dataFormatada()}")
        Text("Hora: ${vm.horaFormatada()}")

        Button(onClick = {
            DatePickerDialog(
                context,
                { _, ano, mes, dia ->
                    val cal = Calendar.getInstance()
                    cal.set(ano, mes, dia)
                    vm.atualizarData(cal.time)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }) {
            Text("Selecionar Data")
        }

        Button(onClick = {
            TimePickerDialog(
                context,
                { _, hora, minuto ->
                    vm.atualizarHora(hora, minuto)
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true
            ).show()
        }) {
            Text("Selecionar Hora")
        }
    }
}
package com.senac.atividade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.senac.atividade.uiLocal.TelaPrincipal
import com.senac.atividade.ui.theme.AtividadeTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AtividadeTheme {
                TelaPrincipal()
            }
        }
    }
}
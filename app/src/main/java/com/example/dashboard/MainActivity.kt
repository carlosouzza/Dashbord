package com.example.dashboard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TelaDashboard()
        }
    }
}

@Composable
fun TelaDashboard() {

    var selecionado by remember {
        mutableStateOf("Vendas")
    }

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            text = "Business Dashboard"
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Tile("Vendas", selecionado == "Vendas") {
                selecionado = "Vendas"
            }

            Tile("Lucro", selecionado == "Lucro") {
                selecionado = "Lucro"
            }

            Tile("Clientes", selecionado == "Clientes") {
                selecionado = "Clientes"
            }

            Tile("Metas", selecionado == "Metas") {
                selecionado = "Metas"
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        PainelDetalhes(selecionado)
    }
}

@Composable
fun Tile(texto: String, ativo: Boolean, onClick: () -> Unit) {

    val cor = if (ativo) Color.Gray else Color.LightGray

    Box(
        modifier = Modifier
            .size(80.dp)
            .background(cor)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(text = texto)
    }
}

@Composable
fun PainelDetalhes(tipo: String) {

    val texto = when (tipo) {
        "Vendas" -> "Total de vendas: R$ 10.000"
        "Lucro" -> "Lucro: R$ 4.000"
        "Clientes" -> "Clientes: 120"
        "Metas" -> "Meta: R$ 15.000"
        else -> ""
    }

    Text(text = texto)
}
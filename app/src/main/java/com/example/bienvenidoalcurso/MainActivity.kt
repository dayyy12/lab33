package com.example.bienvenidoalcurso

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons // 👈 ¡NUEVA IMPORTACIÓN!
import androidx.compose.material.icons.rounded.Call // 👈 ¡NUEVA IMPORTACIÓN!
import androidx.compose.material.icons.rounded.Email // 👈 ¡NUEVA IMPORTACIÓN!
import androidx.compose.material.icons.rounded.Share // 👈 ¡NUEVA IMPORTACIÓN!
import androidx.compose.material3.Button
import androidx.compose.material3.Icon // 👈 ¡NUEVA IMPORTACIÓN!
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bienvenidoalcurso.ui.theme.BienvenidoAlCursoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BienvenidoAlCursoTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFE3FCEF) // Un color verde muy claro similar al de la imagen
                ) {
                    BusinessCard() // Renombramos a BusinessCard para reflejar el nuevo diseño
                }
            }
        }
    }
}

@Composable
fun BusinessCard() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Parte superior: Imagen de Android
        Image(
            painter = painterResource(id = R.drawable.airbag), // Necesitarás un logo de Android en tus drawables
            contentDescription = "Android Logo",
            modifier = Modifier.size(120.dp) // Tamaño del logo
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Tus textos originales
        Text(
            text = "Bienvenido al curso!",
            fontSize = 32.sp, // Aumentado para que sea más prominente como "Jennifer Doe"
            fontWeight = FontWeight.Light, // Ligeramente más delgado para coincidir con la fuente
            color = Color.Black // Color de texto
        )

        Text(
            text = "Hola, Dayron!",
            fontSize = 18.sp,
            color = Color(0xFF006400) // Un verde oscuro similar al de "Android Developer Extraordinaire"
        )

        Spacer(modifier = Modifier.height(100.dp)) // Espacio grande para empujar la información de contacto hacia abajo

        // Información de contacto
        Column(
            horizontalAlignment = Alignment.Start, // Alineamos los elementos de contacto a la izquierda
            modifier = Modifier.padding(start = 60.dp) // Un padding para que no estén pegados al borde
        ) {
            ContactRow(icon = Icons.Rounded.Call, text = "+11 (123) 444 555 666")
            ContactRow(icon = Icons.Rounded.Share, text = "@Cayalta")
            ContactRow(icon = Icons.Rounded.Email, text = "dayron.cayalta@android.com")
        }
    }
}

@Composable
fun ContactRow(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null, // No se necesita descripción para un icono puramente decorativo
            tint = Color.DarkGray, // Color del icono
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.size(16.dp))
        Text(text = text, fontSize = 16.sp, color = Color.Black)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBusinessCard() {
    BienvenidoAlCursoTheme {
        BusinessCard()
    }
}
package com.example.equiposbio.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.equiposbio.ui.components.CustomTextField
import com.google.firebase.auth.FirebaseAuth

/**
 * Interfaz de inicio de sesión para el sistema de gestión de equipos biomédicos.
  */
@Composable
fun LoginScreen(OnNavegarHome: () -> Unit, auth: FirebaseAuth) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false)}
    var  login by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Equipos Biomédicos",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        
        Text(
            text = "Gestión y Control de Inventario",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Campo de Usuario/Email usando el componente reutilizable
        CustomTextField(
            value = email,
            onValueChange = { email = it },
            label = "Usuario o Email",
            leadingIcon = Icons.Filled.Person
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo de Contraseña
        CustomTextField(
            value = password,
            onValueChange = { password = it },
            label = "Contraseña",
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Botón de Ingreso
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = MaterialTheme.shapes.medium,
            onClick = {
                auth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            login = "Accediendo al Home"
                            OnNavegarHome()
                        } else {
                            // Manejar el error de inicio de sesión
                            login = "Error de inicio de sesión"
                        }
                    }
            }
        ) {
            Text("INICIAR SESIÓN", fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(login, fontSize = 16.sp)

    }
}
package com.example.challenge1 // OJO: Cambia esto por la primera línea que tenías en tu archivo original

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Color azul principal de tu diseño
val PrimaryBlue = Color(0xFF1F41BB)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Este es nuestro "Navegador" casero para principiantes
                    var currentScreen by remember { mutableStateOf("Start") }

                    when (currentScreen) {
                        "Start" -> StartScreen(
                            onLoginClick = { currentScreen = "Login" },
                            onRegisterClick = { currentScreen = "Register" }
                        )
                        "Login" -> LoginScreen(
                            onCreateAccountClick = { currentScreen = "Register" }
                        )
                        "Register" -> RegisterScreen(
                            onAlreadyAccountClick = { currentScreen = "Login" }
                        )
                    }
                }
            }
        }
    }
}

// --- PANTALLA 1: INICIO ---
@Composable
fun StartScreen(onLoginClick: () -> Unit, onRegisterClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Aquí iría tu imagen: Image(painter = painterResource(id = R.drawable.tu_imagen), contentDescription = null)
        Spacer(modifier = Modifier.height(50.dp))

        Text(
            text = "Discover Your\nDream Job here",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryBlue,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Explore all the existing job roles based on your interest and study major",
            fontSize = 16.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(64.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = onLoginClick,
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .padding(end = 8.dp)
            ) {
                Text("Login", fontSize = 18.sp, color = Color.White)
            }

            TextButton(
                onClick = onRegisterClick,
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .padding(start = 8.dp)
            ) {
                Text("Register", fontSize = 18.sp, color = Color.Black)
            }
        }
    }
}

// --- PANTALLA 2: LOGIN ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(onCreateAccountClick: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(64.dp))
        Text("Login here", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = PrimaryBlue)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Welcome back you've\nbeen missed!", fontSize = 20.sp, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center)

        Spacer(modifier = Modifier.height(48.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))
        Text("Forgot your password?", color = PrimaryBlue, fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.End))

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { /* Lógica de login */ },
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
        ) {
            Text("Sign in", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(24.dp))
        TextButton(onClick = onCreateAccountClick) {
            Text("Create new account", color = Color.DarkGray, fontWeight = FontWeight.Bold)
        }
    }
}

// --- PANTALLA 3: REGISTRO ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(onAlreadyAccountClick: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(64.dp))
        Text("Create Account", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = PrimaryBlue)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Create an account so you can explore all the existing jobs", fontSize = 16.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(horizontal = 16.dp))

        Spacer(modifier = Modifier.height(48.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = { Text("Confirm Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { /* Lógica de registro */ },
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
        ) {
            Text("Sign up", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(24.dp))
        TextButton(onClick = onAlreadyAccountClick) {
            Text("Already have an account", color = Color.DarkGray, fontWeight = FontWeight.Bold)
        }
    }
}
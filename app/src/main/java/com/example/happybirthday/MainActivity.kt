package com.example.happybirthday

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.happybirthday.ui.theme.HappyBirthdayTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HappyBirthdayTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BusinessCard()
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
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HeaderSection(
            name = "Juan Camilo Castaño",
            title = "Estudiante ingenieria informatica"
        )
        Spacer(modifier = Modifier.height(40.dp))
        ContactSection(
            phone = "+57 319 318 1505",
            email = "juanc.castano621@gmail.com",
            social = "juan.castano39152@ucaldas.edu.co"
        )
    }
}

@Composable
fun HeaderSection(name: String, title: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // ⚠️ Asegúrate de tener android_logo.png en res/drawable
        Image(
            painter = painterResource(id = R.drawable.fotoperfil),
            contentDescription = "Logo de Android",
            modifier = Modifier
                .size(100.dp)
                .padding(bottom = 8.dp)
        )
        Text(
            text = name,
            fontSize = 32.sp,
            color = Color.Black
        )
        Text(
            text = title,
            fontSize = 18.sp,
            color = Color(0xFF3DDC84)
        )
    }
}

@Composable
fun ContactSection(phone: String, email: String, social: String) {
    Column(
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row {
            Icon(
                imageVector = Icons.Default.Phone,
                contentDescription = "Teléfono",
                tint = Color(0xFF3DDC84)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = phone)
        }
        Row {
            Icon(
                imageVector = Icons.Default.Email,
                contentDescription = "Email",
                tint = Color(0xFF3DDC84)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = email)
        }
        Row {
            Icon(
                imageVector = Icons.Default.Share,
                contentDescription = "Red social",
                tint = Color(0xFF3DDC84)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = social)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    HappyBirthdayTheme {
        BusinessCard()
    }
}

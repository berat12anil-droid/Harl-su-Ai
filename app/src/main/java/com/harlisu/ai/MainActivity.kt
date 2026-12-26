package com.harlisu.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HarlisuAI() }
    }
}

@Composable
fun HarlisuAI() {
    var message by remember { mutableStateOf("") }
    val messages = remember { mutableStateListOf("Merhaba! Ben Harlısu AI. Sana nasıl yardımcı olabilirim?") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F8F1))
            .padding(16.dp)
    ) {
        Text("🍃 HARLISU AI", fontSize = 27.sp, color = Color(0xFF176B3A))
        Text("Geleceğin Asistanı", color = Color.Gray)

        Spacer(Modifier.height(20.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(messages) { item ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp),
                    shape = RoundedCornerShape(14.dp),
                    elevation = 3.dp
                ) {
                    Text(item, modifier = Modifier.padding(14.dp))
                }
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            TextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Bir şey sor...") }
            )
            Button(onClick = {
                if (message.isNotBlank()) {
                    messages.add("Sen: $message")
                    messages.add("Harlısu AI: Merhaba! Sorunu aldım. 🍃")
                    message = ""
                }
            }) {
                Text("Gönder")
            }
        }
    }
}

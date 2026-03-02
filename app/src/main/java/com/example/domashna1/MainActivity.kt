package com.example.domashna1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domashna1.ui.theme.Domashna1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Domashna1Theme {
                FavoriteTwitterScreen()
            }
        }
    }
}

@Composable
fun FavoriteTwitterScreen() {

    var query by remember { mutableStateOf("") }
    var tag by remember { mutableStateOf("") }

    val tags = listOf("AndroidFP", "Deitel", "Google", "iPhoneFP", "JavaFP", "JavaHTP")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = "Favorite Twitter Searches",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Enter Twitter search query here") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            OutlinedTextField(
                value = tag,
                onValueChange = { tag = it },
                label = { Text("Tag your query") },
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = { /* Save action */ }) {
                Text("Save")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Tagged Searches",
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        tags.forEach {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE0A84F))
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = it)
                Button(onClick = { /* Edit action */ }) {
                    Text("Edit")
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { /* Clear action */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Clear Tags")
        }
    }

}
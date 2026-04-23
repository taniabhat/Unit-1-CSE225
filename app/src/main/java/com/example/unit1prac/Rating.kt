package com.example.unit1prac

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.unit1prac.ui.theme.Unit1pracTheme

class RatingActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Unit1pracTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RatingScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun RatingScreen(modifier: Modifier = Modifier) {
    var rating by remember { mutableIntStateOf(0) }
    var feedback by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "How was your experience?",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Custom Rating Bar
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            for (i in 1..5) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Star $i",
                    tint = if (i <= rating) Color(0xFFFFB300) else Color.LightGray,
                    modifier = Modifier
                        .size(48.dp)
                        .clickable { rating = i }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        
        val statusText = when (rating) {
            1 -> "Poor 😞"
            2 -> "Fair 😐"
            3 -> "Good 🙂"
            4 -> "Very Good 😃"
            5 -> "Excellent! 🤩"
            else -> "Tap to rate"
        }

        Text(
            text = statusText,
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Comment Field
        OutlinedTextField(
            value = feedback,
            onValueChange = { feedback = it },
            label = { Text("Add a comment (Optional)") },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 3
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { /* Handle submit */ },
            modifier = Modifier.fillMaxWidth(),
            enabled = rating > 0,
            shape = MaterialTheme.shapes.medium,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Yellow,
                contentColor = Color.Black,
                disabledContainerColor = Color.Yellow.copy(alpha = 0.5f),
                disabledContentColor = Color.Black.copy(alpha = 0.5f)
            )
        ) {
            Text("Submit Rating", fontSize = 16.sp)
        }
    }
}

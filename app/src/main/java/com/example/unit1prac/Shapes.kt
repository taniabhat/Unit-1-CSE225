package com.example.unit1prac

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Blue
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.unit.dp


class Shapes: ComponentActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShapeScreen()
        }
    }
}
@Composable
fun ShapeScreen(){
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(text = "Shapes Demo..", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(20.dp))

        //Rounded Rectangle
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(
                    color=Color(0xFF2196F3),
                    shape = RoundedCornerShape(16.dp)
                )
        )

        Spacer(modifier = Modifier.height(20.dp))
        //Rectangle
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(
                    color=Color(0xFFE91E63)
                )
        )
        Spacer(modifier = Modifier.height(20.dp))

        //Circle
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(
                    color=Color(0xFF4CAF50),
                    shape = CircleShape
                )
        )

       Spacer(modifier = Modifier.height(20.dp))

       // cut corner shape
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(
                    color=Color(0xFFFFC107),
                    shape = CutCornerShape(16.dp)
                )
        )
    }

}



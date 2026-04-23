package com.example.unit1prac

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class ScrollViewTask : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Column {
                HorizontalScrollExample()
                ScrollExample()
                NestedScrollExample()
            }
        }
    }
}

@Composable
fun ScrollExample(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()
    Column(
        modifier = modifier
            .height(500.dp)
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        for (i in 1..60) {
            Text(
                text = "Item $i",
                fontSize = 22.sp,
                modifier = Modifier.padding(10.dp)
            )
        }
    }
}

@Composable
fun HorizontalScrollExample(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()
    Row(
        modifier = modifier
            .horizontalScroll(scrollState)
            .padding(top = 36.dp)
    ) {
        for (i in 1..20) {
            Text(
                text = "Item $i  ",
                fontSize = 20.sp,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
fun NestedScrollExample(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()
    Column(
        modifier = modifier
            .height(300.dp)
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        Text(
            text = "Top Section",
            fontSize = 24.sp,
            modifier = Modifier.padding(10.dp)
        )
        LazyColumn(
            modifier = Modifier.height(300.dp)
        ) {
            items(20) { index ->
                Text(
                    text = "Nested Item $index",
                    fontSize = 20.sp,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
        Text(
            text = "Bottom Section",
            fontSize = 24.sp,
            modifier = Modifier.padding(10.dp)
        )
    }
}

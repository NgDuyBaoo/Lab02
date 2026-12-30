    package com.example.lab02_composecounter

    import android.os.Bundle
    import androidx.activity.ComponentActivity
    import androidx.activity.compose.setContent
    import androidx.compose.foundation.layout.*
    import androidx.compose.material3.*
    import androidx.compose.runtime.*
    import androidx.compose.ui.Alignment
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.unit.dp

    class MainActivity : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContent { MaterialTheme { Surface { CounterScreen() } } }
        }
    }

    @Composable
    fun CounterScreen() {
        var count by remember { mutableStateOf(0) }

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Hello World – Jetpack Compose")
            Text("Họ tên: Nguyễn Duy Bảo")
            Text("MSSV: 22090006")
            Text("$count", style = MaterialTheme.typography.displayLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { if (count > 0) count-- }) { Text("−") }
                Button(onClick = { count = 0 }) { Text("Reset") }
                Button(onClick = { count++ }) { Text("+") }
            }
        }
    }
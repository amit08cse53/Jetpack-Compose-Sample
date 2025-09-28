package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column // Added for structuring ListItemView
import androidx.compose.foundation.layout.PaddingValues // Added for LazyRow content padding
import androidx.compose.foundation.layout.Spacer // Added for spacing
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height // Added for Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width // Added for horizontal item width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow // Added for horizontal scrolling
import androidx.compose.foundation.lazy.items // Keep this for both LazyColumn and LazyRow
import androidx.compose.material3.Card // Optional: for better visual separation of horizontal items
import androidx.compose.material3.CardDefaults // Optional
import androidx.compose.material3.MaterialTheme // Optional: for text styling
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment // Added for aligning horizontal item content
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val myListData =
                        List(100) { index -> "Vertical Item Row #${index + 1}" } // Updated name for clarity
                    MyListView(
                        items = myListData,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MyListView(items: List<String>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(items) { verticalItemText ->
            ListItemView(mainItemText = verticalItemText) // Changed parameter name for clarity
        }
    }
}

@Composable
fun ListItemView(mainItemText: String, modifier: Modifier = Modifier) {
    val randomBackgroundColor = remember { // Background for the whole vertical item
        Color(Random.nextInt(256), Random.nextInt(256), Random.nextInt(256), alpha = 50) // Lighter alpha
    }

    Column( // Each vertical item is now a Column
        modifier = modifier
            .fillMaxWidth()
            .background(randomBackgroundColor)
            .padding(vertical = 8.dp) // Padding for the Column content
    ) {
        Text( // Text for the vertical item itself
            text = mainItemText,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(8.dp)) // Space between vertical item text and LazyRow

        // Data for the horizontal row (20 elements)
        val horizontalItems = remember(mainItemText) { // Re-calculate if mainItemText changes
            List(20) { index -> "$mainItemText - HItem ${index + 1}" }
        }

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp) // Padding for the content within LazyRow
        ) {
            items(horizontalItems) { horizontalItemText ->
                HorizontalListItem(text = horizontalItemText)
            }
        }
    }
}

@Composable
fun HorizontalListItem(text: String, modifier: Modifier = Modifier) {
    val randomItemColor = remember { // Each horizontal item gets its own random color
        Color(Random.nextInt(256), Random.nextInt(256), Random.nextInt(256))
    }
    Card( // Using Card for better visual appearance of horizontal items
        modifier = modifier
            .width(100.dp) // Fixed width for horizontal items
            .padding(end = 8.dp), // Space between horizontal items
        colors = CardDefaults.cardColors(containerColor = randomItemColor)
    ) {
        Text(
            text = text,
            modifier = Modifier
                .padding(8.dp)
                .align(Alignment.CenterHorizontally), // Center text in Card
            color = Color.White // Text color for better contrast on random backgrounds
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MyListViewPreview() {
    MyApplicationTheme {
        val previewListData = List(5) { index -> "Preview Vertical Item #${index + 1}" }
        MyListView(items = previewListData)
    }
}

// Greeting and its preview remain unchanged
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!", modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}

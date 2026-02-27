package com.example.student

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.student.ui.theme.StudentTheme
import kotlinx.coroutines.delay

class StudentApp : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentTheme {
                StudentCourse()
            }
        }
    }
}

@Composable
fun StudentCourse() {

    var showSplash by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        delay(3000)
        showSplash = false
    }


    if (showSplash) {

        Column(horizontalAlignment = Alignment.CenterHorizontally , verticalArrangement=Arrangement.Center,modifier=Modifier.fillMaxSize().background(Color.Black)) {
            Image(
                painter=painterResource(id=R.drawable.hat),
                contentDescription="Task",
                modifier=Modifier.size(180.dp).padding(bottom=16.dp)

            )
            Text(
                text = " Student App",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )


            Spacer(Modifier.padding(10.dp))
            Text(
                text = "Loading...",
                color = Color.White,
                fontSize = 20.sp
            )
            Spacer(modifier = Modifier.height(16.dp))
            LinearProgressIndicator(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp),
                color = Color.White,
                trackColor = Color.Gray
            )
        }
    }

    else {

        val courses = listOf(

            Triple("Lists and Grids in Compose", "6 Hours", 5),
            Triple("Scroll and Nested Scroll", "4 Hours", 4),
            Triple("Splash Screen with LaunchedEffect", "3 Hours", 5),
            Triple("ProgressBar in Compose", "2 Hours", 4),
            Triple("Custom Rating Bar", "4 Hours", 5),
            Triple("Splash Screen", "3 Hours", 4),
            Triple("Intents in Android", "5 Hours", 5),
            Triple("Pending Intents", "4 Hours", 4),
            Triple("Intents vs Pending Intents", "3 Hours", 4),
            Triple("Alarm Manager", "5 Hours", 3),
            Triple("Job Scheduler", "5 Hours", 4),

        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(courses) { (name, duration, stars) ->
                var rating by remember { mutableStateOf(stars) }
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                    Text(text = name, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Duration: $duration", fontSize = 14.sp, color = Color.Gray)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row {
                        for (i in 1..5) {
                            Icon(
                                imageVector = if (i <= rating) Icons.Filled.Star else Icons.Outlined.Star,
                                contentDescription = null,
                                tint = if (i <= rating) Color(0xFFFFD700) else Color.Gray,
                                modifier = Modifier.size(20.dp).clickable { rating = i }
                            )
                        }
                    }
                }

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudentAppPreview() {
    StudentTheme {
        StudentCourse()
    }
}

package hr.ferit.mihaellackovic.productivityoptimizer.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HelpScreen() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(WindowInsets.systemBars.asPaddingValues())
                .padding(horizontal = 24.dp, vertical = 16.dp),
        ) {
            Text(
                text = "Need any help?",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                item {
                    HelpCard(
                        title = "Timer & Focus Sessions",
                        content = "Use the Timer screen to start 25-minute work sessions. Tap the play button to start. Use reset to stop and reset the session."
                    )
                }

                item {
                    HelpCard(
                        title = "Task List",
                        content = "Add tasks in the Timer screen by typing and pressing the 'Done' key. Tap checkboxes to mark as complete. Delete tasks with the trash icon."
                    )
                }

                item {
                    HelpCard(
                        title = "Quotes",
                        content = "Stay motivated! Visit the Quotes screen to view inspiring quotes. Tap the + icon to add your own. You can delete any quote anytime."
                    )
                }

                item {
                    HelpCard(
                        title = "Firebase Sync",
                        content = "All your tasks and quotes are securely saved in Firebase — accessible on any device with your account."
                    )
                }
            }
        }
}

@Composable
fun HelpCard(title: String, content: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color.Gray,
                shape = RoundedCornerShape(20.dp)
                ),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4))

    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = content,
                fontSize = 14.sp,
                color = Color.Black
            )
        }
    }
}

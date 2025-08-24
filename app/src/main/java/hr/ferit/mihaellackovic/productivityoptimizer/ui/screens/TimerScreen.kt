package hr.ferit.mihaellackovic.productivityoptimizer.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import hr.ferit.mihaellackovic.productivityoptimizer.model.Task
import hr.ferit.mihaellackovic.productivityoptimizer.ui.theme.NoteCardColor
import hr.ferit.mihaellackovic.productivityoptimizer.ui.theme.WarmYellow
import hr.ferit.mihaellackovic.productivityoptimizer.viewmodel.TaskViewModel
import hr.ferit.mihaellackovic.productivityoptimizer.viewmodel.TimerViewModel

@Composable
fun TimerScreen(
    timerViewModel: TimerViewModel,
    taskViewModel: TaskViewModel
) {
    val timeLeft by timerViewModel.timeLeft.collectAsState()
    val isRunning by timerViewModel.isRunning.collectAsState()
    val taskList by taskViewModel.tasks.collectAsState(initial = emptyList())

    var newTaskText by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    val totalSeconds = 25 * 60
    val currentSeconds = timeLeft.split(":").let {
        val min = it.getOrNull(0)?.toIntOrNull() ?: 0
        val sec = it.getOrNull(1)?.toIntOrNull() ?: 0
        (min * 60 + sec).coerceAtMost(totalSeconds)
    }
    val progress = 1f - (currentSeconds / totalSeconds.toFloat())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(WindowInsets.systemBars.asPaddingValues())
            .padding(horizontal = 24.dp, vertical = 16.dp),
    ) {
        Text(
            text = "Get ready to focus!",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
        )

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .size(220.dp)
                .align(Alignment.CenterHorizontally),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val strokeWidth = 8.dp.toPx()
                drawArc(
                    color = WarmYellow.copy(alpha = 0.3f),
                    startAngle = -90f,
                    sweepAngle = 360f,
                    useCenter = false,
                    style = Stroke(strokeWidth)
                )
                drawArc(
                    color = Color.Gray,
                    startAngle = -90f,
                    sweepAngle = 360f * (1 - progress),
                    useCenter = false,
                    style = Stroke(strokeWidth)
                )
            }
            Box(
                modifier = Modifier
                    .size(180.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = timeLeft,
                    fontSize = 50.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.align(Alignment.CenterHorizontally),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = { timerViewModel.toggleTimer() },
                modifier = Modifier.focusProperties { canFocus = false }
            ) {
                Text(if (isRunning) "Pause" else "Start")
            }

            Button(
                onClick = { timerViewModel.resetTimer() },
                modifier = Modifier.focusProperties { canFocus = false }
            ) {
                Text("Reset")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = newTaskText,
            onValueChange = { newTaskText = it },
            label = { Text("Add new task") },
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(
                onDone = {
                    if (newTaskText.isNotBlank()) {
                        taskViewModel.addTask(newTaskText)
                        newTaskText = ""
                        focusManager.clearFocus()
                        keyboardController?.hide()
                    }
                }
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Your Tasks",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(taskList) { task ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = NoteCardColor),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = 1.dp,
                            color = Color.Gray,
                            shape = RoundedCornerShape(20.dp)
                        )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .clickable { onToggleTaskDone(taskViewModel, task) },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = task.completed,
                            onCheckedChange = { onToggleTaskDone(taskViewModel, task) }
                        )

                        Text(
                            text = task.text,
                            modifier = Modifier.weight(1f),
                            fontWeight = FontWeight.Medium,
                            color = if (task.completed) Color.Gray else Color.Unspecified,
                            style = if (task.completed) {
                                LocalTextStyle.current.copy(textDecoration = TextDecoration.LineThrough)
                            } else {
                                LocalTextStyle.current
                            }
                        )

                        IconButton(onClick = { taskViewModel.deleteTask(task) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete")
                        }
                    }
                }
            }
        }
    }
}

private fun onToggleTaskDone(taskViewModel: TaskViewModel, task: Task) {
    taskViewModel.toggleTaskDone(task)
}

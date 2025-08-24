package hr.ferit.mihaellackovic.productivityoptimizer.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import hr.ferit.mihaellackovic.productivityoptimizer.ui.theme.NoteCardColor
import hr.ferit.mihaellackovic.productivityoptimizer.viewmodel.QuoteViewModel

@Composable
fun QuoteScreen(quoteViewModel: QuoteViewModel) {
    val quotes by quoteViewModel.quotes.collectAsState()
    var quoteText by remember { mutableStateOf("") }
    var authorText by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(WindowInsets.systemBars.asPaddingValues())
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        Text(
            text = "Be inspired",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
        )

        OutlinedTextField(
            value = quoteText,
            onValueChange = { quoteText = it },
            shape = RoundedCornerShape(20.dp),
            label = { Text("Add a new quote") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Next)
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = authorText,
            onValueChange = { authorText = it },
            shape = RoundedCornerShape(20.dp),
            label = { Text("Author") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(
                onDone = {
                    if (quoteText.isNotBlank() && authorText.isNotBlank()) {
                        quoteViewModel.addQuote(quoteText, authorText)
                        quoteText = ""
                        authorText = ""
                        focusManager.clearFocus()
                    }
                }
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text("All Quotes", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(quotes) { quote ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = NoteCardColor),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(10.dp),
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
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = "\"${quote.text}\"", fontWeight = FontWeight.Medium)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "- ${quote.author}",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Row {
                            IconButton(onClick = { quoteViewModel.toggleStarQuote(quote) }) {
                                Icon(
                                    imageVector = if (quote.starred) Icons.Filled.Star else Icons.Outlined.StarOutline,
                                    contentDescription = "Star quote",
                                    tint = if (quote.starred) Color(0xFFFFC107) else Color.Gray
                                )
                            }
                            IconButton(onClick = { quoteViewModel.deleteQuote(quote) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete quote")
                            }
                        }
                    }
                }
            }
        }
    }
}

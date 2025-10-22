package com.example.magaassistant.feature.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.magaassistant.R
import com.example.magaassistant.viewmodel.ChatAuthor
import com.example.magaassistant.viewmodel.ChatMessage
import com.example.magaassistant.viewmodel.ChatViewModel
import com.example.magaassistant.viewmodel.MagaViewModelFactory

@Composable
fun ChatRoute(
    modifier: Modifier = Modifier,
    viewModel: ChatViewModel = viewModel(factory = MagaViewModelFactory())
) {
    val messages by viewModel.messages.collectAsStateWithLifecycle()
    val isProcessing by viewModel.isProcessing.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(error) {
        if (error != null) {
            snackbarHostState.showSnackbar(error.toString())
            viewModel.dismissError()
        }
    }

    ChatScreen(
        messages = messages,
        isProcessing = isProcessing,
        onSendMessage = viewModel::sendMessage,
        onClearHistory = viewModel::clearHistory,
        snackbarHostState = snackbarHostState,
        modifier = modifier
    )
}

@Composable
private fun ChatScreen(
    messages: List<ChatMessage>,
    isProcessing: Boolean,
    onSendMessage: (String) -> Unit,
    onClearHistory: () -> Unit,
    snackbarHostState: SnackbarHostState,
    modifier: Modifier = Modifier
) {
    var input by remember { mutableStateOf("") }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        AssistChip(
                            onClick = onClearHistory,
                            label = { Text(text = stringResource(id = R.string.clear_conversation)) },
                            colors = AssistChipDefaults.assistChipColors()
                        )
                    }
                }
                items(messages) { message ->
                    MessageBubble(message = message)
                }
                if (isProcessing) {
                    item {
                        Text(
                            text = stringResource(id = R.string.analyzing),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text(text = stringResource(id = R.string.chat_hint)) },
                    maxLines = 4
                )
                IconButton(
                    onClick = {
                        val trimmed = input.trim()
                        if (trimmed.isNotEmpty()) {
                            onSendMessage(trimmed)
                            input = ""
                        }
                    },
                    enabled = input.isNotBlank()
                ) {
                    Icon(
                        imageVector = Icons.Filled.Send,
                        contentDescription = stringResource(id = R.string.send)
                    )
                }
            }
        }
    }
}

@Composable
private fun MessageBubble(message: ChatMessage) {
    val arrangement = when (message.author) {
        ChatAuthor.USER -> Arrangement.End
        ChatAuthor.ASSISTANT,
        ChatAuthor.SYSTEM -> Arrangement.Start
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = arrangement
    ) {
        SurfaceBubble(message = message)
    }
}

@Composable
private fun SurfaceBubble(message: ChatMessage) {
    val background = when (message.author) {
        ChatAuthor.USER -> Color(0xFF4F378B)
        ChatAuthor.ASSISTANT -> Color(0xFFEADDFF)
        ChatAuthor.SYSTEM -> Color(0xFFE0E0E0)
    }
    val textColor = if (message.author == ChatAuthor.USER) Color.White else Color.Black

    Surface(
        modifier = Modifier.padding(horizontal = 8.dp),
        color = background,
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = message.text, color = textColor)
            if (message.tags.isNotEmpty()) {
                Text(
                    text = "Tags: ${message.tags.joinToString()}",
                    style = MaterialTheme.typography.labelSmall,
                    color = textColor
                )
            }
            message.eventSummary?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.labelSmall,
                    color = textColor
                )
            }
        }
    }
}

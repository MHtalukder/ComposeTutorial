package com.probeshpath.composetutorial.ui.screen

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.probeshpath.composetutorial.ui.screen.components.MessageCard
import com.probeshpath.composetutorial.ui.viewmodel.ChatViewModel

@Composable
fun ChatScreen(viewModel: ChatViewModel) {
    val messages by viewModel.messages.collectAsState()

    LazyColumn {
        items(messages) { message ->
            MessageCard(message)
        }
    }
}
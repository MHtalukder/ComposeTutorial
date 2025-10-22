package com.probeshpath.composetutorial.domain.usecase

import com.probeshpath.composetutorial.data.model.Message
import com.probeshpath.composetutorial.data.repository.MessageRepository

class GetMessagesUseCase(
    private val repository: MessageRepository
) {
    operator fun invoke(): List<Message> = repository.getMessages()
}
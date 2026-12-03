package com.augusto.rocketia.domain.usecase

import com.augusto.rocketia.domain.repository.AIChatRepository

class SendUserQuestionUseCase(
    private val repository: AIChatRepository
) {
    suspend operator fun invoke(question: String) {
        repository.sendUserQuestion(question = question)
    }
}
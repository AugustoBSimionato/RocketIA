package com.augusto.rocketia.domain.usecase

import com.augusto.rocketia.domain.repository.AIChatRepository
import kotlinx.coroutines.flow.firstOrNull

class CheckHasSelectedStackUseCase (
    private val repository: AIChatRepository
) {

    suspend operator fun invoke(): Boolean = repository.selectedStack.firstOrNull()?.isNotEmpty() == true
}
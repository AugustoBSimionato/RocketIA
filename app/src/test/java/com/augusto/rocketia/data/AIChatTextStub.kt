package com.augusto.rocketia.data

import com.augusto.rocketia.data.local.database.AIChatTextEntity
import com.augusto.rocketia.domain.model.AIChatTextType

fun createAIChatTextEntityStub(from: AIChatTextType?, text: String = "text", stack: String = "stack"): AIChatTextEntity =
    AIChatTextEntity(
        from = from?.name ?: "UNKNOWN",
        stack = stack,
        text = text,
        dateTime = 0L
    )
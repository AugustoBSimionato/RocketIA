package com.augusto.rocketia.ui.event

sealed interface WelcomeUiEvent {
    object CheckHasSelectedStack: WelcomeUiEvent
}
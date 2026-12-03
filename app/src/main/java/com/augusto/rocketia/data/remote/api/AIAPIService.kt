package com.augusto.rocketia.data.remote.api

interface AIAPIService {
    suspend fun sendPrompt(stack: String, question: String) : String?
}

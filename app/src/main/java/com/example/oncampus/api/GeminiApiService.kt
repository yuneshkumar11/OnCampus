package com.example.oncampus.api
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Body
interface GeminiApiService {

    @Headers("Content-Type: application/json")
    @POST("v1beta/models/gemini-pro:generateContent")
    suspend fun generateContent(
        @Body request: GeminiRequest
    ): GeminiResponse
}
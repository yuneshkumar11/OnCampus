package com.example.oncampus

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.oncampus.api.*
import kotlinx.coroutines.launch

class HelpSupportActivity : AppCompatActivity() {

    private lateinit var chatContainer: LinearLayout
    private lateinit var etMessage: EditText
    private lateinit var btnSend: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_help_support)

        chatContainer = findViewById(R.id.chatContainer)
        etMessage = findViewById(R.id.etMessage)
        btnSend = findViewById(R.id.btnSend)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        showAiMessage("Hello! I'm your onCampus AI assistant. How can I help you today?")

        btnSend.setOnClickListener {
            val msg = etMessage.text.toString().trim()
            if (msg.isNotEmpty()) {
                sendUserMessage(msg)
                etMessage.setText("")
                requestGeminiResponse(msg)
            }
        }
    }

    private fun sendUserMessage(text: String) {
        val view = LayoutInflater.from(this)
            .inflate(R.layout.chat_user_item, chatContainer, false)

//        view.findViewById<TextView>(R.id.tvUserMessage).text = text
//        chatContainer.addView(view)
    }

    private fun showAiMessage(text: String) {
        val view = LayoutInflater.from(this)
            .inflate(R.layout.chat_ai_item, chatContainer, false)

        view.findViewById<TextView>(R.id.tvAiMessage).text = text
        chatContainer.addView(view)
    }

    private fun requestGeminiResponse(userMsg: String) {
        lifecycleScope.launch {

            val request = GeminiRequest(
                contents = listOf(
                    Content(
                        parts = listOf(Part(userMsg))
                    )
                )
            )

            try {
                val response = GeminiRepository.api.generateContent(request)
                val text = response.candidates.firstOrNull()
                    ?.content?.parts?.firstOrNull()?.text ?: "Sorry, I have no answer."

                showAiMessage(text)

            } catch (e: Exception) {
                showAiMessage("Error: ${e.localizedMessage}")
            }
        }
    }
}

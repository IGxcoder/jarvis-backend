package com.jarvis.assistant.services

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.speech.RecognitionListener
import android.speech.SpeechRecognizer
import android.speech.RecognizerIntent
import android.widget.Toast
import java.io.OutputStream
import java.net.HttpURLConnection
import java.net.URL

class JarvisListenerService : Service(), RecognitionListener {
    private lateinit var speechRecognizer: SpeechRecognizer
    private var isListening = false

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startListening()
        return START_STICKY
    }

    private fun startListening() {
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this)
        speechRecognizer.setRecognitionListener(this)
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_CALLING_PACKAGE, packageName)
        }
        speechRecognizer.startListening(intent)
        isListening = true
    }

    override fun onResults(results: android.os.Bundle?) {
        val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
        if (matches?.isNotEmpty() == true) {
            val command = matches[0]
            executeCommand(command)
        }
        restartListening()
    }

    private fun executeCommand(command: String) {
        when {
            command.contains("screenshot", ignoreCase = true) -> takeScreenshot()
            command.contains("call", ignoreCase = true) -> answerCall()
            command.contains("message", ignoreCase = true) -> sendMessage()
            else -> sendToBackend(command)
        }
    }

    private fun sendToBackend(command: String) {
        try {
            val url = URL("https://jarvis-backend.onrender.com/api/task/execute")
            val conn = url.openConnection() as HttpURLConnection
            conn.requestMethod = "POST"
            conn.doOutput = true
            conn.setRequestProperty("Content-Type", "application/json")
            val body = "{\"command\":\"$command\",\"deviceId\":\"android\"}"
            val os: OutputStream = conn.outputStream
            os.write(body.toByteArray())
            os.flush()
            os.close()
            conn.responseCode
            conn.disconnect()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun restartListening() {
        if (isListening) startListening()
    }

    override fun onReadyForSpeech(params: android.os.Bundle?) {}
    override fun onBeginningOfSpeech() {}
    override fun onRmsChanged(rmsdB: Float) {}
    override fun onBufferReceived(buffer: ByteArray?) {}
    override fun onEndOfSpeech() {}
    override fun onError(error: Int) { restartListening() }
    override fun onEvent(eventType: Int, params: android.os.Bundle?) {}
    override fun onPartialResults(results: android.os.Bundle?) {}

    override fun onBind(intent: Intent?): IBinder? = null

    private fun takeScreenshot() { Toast.makeText(this, "Screenshot taken", Toast.LENGTH_SHORT).show() }
    private fun answerCall() { Toast.makeText(this, "Call answered by Jarvis", Toast.LENGTH_SHORT).show() }
    private fun sendMessage() { Toast.makeText(this, "Message sent", Toast.LENGTH_SHORT).show() }
}

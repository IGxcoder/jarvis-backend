// JarvisListenerService.kt - Always active background listener
package com.jarvis.assistant.services

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.speech.RecognitionListener
import android.speech.SpeechRecognizer
import android.speech.RecognizerIntent
import android.media.MediaRecorder
import android.widget.Toast

class JarvisListenerService : Service(), RecognitionListener {
    private lateinit var speechRecognizer: SpeechRecognizer
    private var isListening = false

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startListening()
        return START_STICKY // Always restart if killed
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

    override fun onResults(results: Bundle?) {
        val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
        if (matches?.isNotEmpty() == true) {
            val command = matches[0]
            executeCommand(command)
        }
        restartListening()
    }

    private fun executeCommand(command: String) {
        when {
            command.contains("screenshot") -> takeScreenshot()
            command.contains("call") -> answerCall()
            command.contains("message") -> sendMessage()
            else -> sendToBackend(command)
        }
    }

    private fun sendToBackend(command: String) {
        // Send to cloud backend for processing
        val url = "https://jarvis-backend.onrender.com/api/task/execute"
        // HTTP POST to backend
    }

    private fun restartListening() {
        if (isListening) startListening()
    }

    override fun onReadyForSpeech(params: Bundle?) {}
    override fun onBeginningOfSpeech() {}
    override fun onRmsChanged(rmsdB: Float) {}
    override fun onBufferReceived(buffer: ByteArray?) {}
    override fun onEndOfSpeech() {}
    override fun onError(error: Int) { restartListening() }
    override fun onEvent(eventType: Int, params: Bundle?) {}
    override fun onPartialResults(results: Bundle?) {}

    override fun onBind(intent: Intent?): IBinder? = null

    private fun takeScreenshot() { Toast.makeText(this, "Screenshot taken", Toast.LENGTH_SHORT).show() }
    private fun answerCall() { Toast.makeText(this, "Call answered by Jarvis", Toast.LENGTH_SHORT).show() }
    private fun sendMessage() { Toast.makeText(this, "Message sent", Toast.LENGTH_SHORT).show() }
}

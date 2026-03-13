package com.example.lifecycle

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var instanceText: TextView
    private lateinit var logText: TextView
    private lateinit var logScroll: ScrollView

    private var instanceId: Int = 0
    
    private var eventCounter: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        instanceText = findViewById(R.id.instanceText)
        logText = findViewById(R.id.logText)
        logScroll = findViewById(R.id.logScroll)

        instanceId = savedInstanceState?.getInt(KEY_INSTANCE_ID) ?: nextInstanceId++
        eventCounter = savedInstanceState?.getInt(KEY_EVENT_COUNTER) ?: 0
        logText.text = savedInstanceState?.getString(KEY_LOG_TEXT).orEmpty()
        refreshInstanceLabel()

        findViewById<Button>(R.id.recreateButton).setOnClickListener {
            appendEvent("Manual recreate() requested")
            recreate()
        }
        findViewById<Button>(R.id.clearButton).setOnClickListener {
            logText.text = ""
            eventCounter = 0
            appendEvent("Log cleared")
        }

        appendEvent("onCreate")
    }

    override fun onStart() {
        super.onStart()
        appendEvent("onStart")
    }

    override fun onResume() {
        super.onResume()
        appendEvent("onResume")
    }

    override fun onPause() {
        appendEvent("onPause")
        super.onPause()
    }

    override fun onStop() {
        appendEvent("onStop")
        super.onStop()
    }

    override fun onRestart() {
        super.onRestart()
        appendEvent("onRestart")
    }

    override fun onDestroy() {
        appendEvent("onDestroy")
        super.onDestroy()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        appendEvent("onSaveInstanceState")
        outState.putInt(KEY_INSTANCE_ID, instanceId)
        outState.putInt(KEY_EVENT_COUNTER, eventCounter)
        outState.putString(KEY_LOG_TEXT, logText.text.toString())
        super.onSaveInstanceState(outState)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        appendEvent("onRestoreInstanceState")
    }

    private fun appendEvent(eventName: String) {
        eventCounter += 1
        val stamp = timeFormat.format(Date())
        val line = "${eventCounter.toString().padStart(2, '0')}. [$stamp] $eventName (instance=$instanceId)"
        logText.append("$line\n")
        Log.d(LOG_TAG, line)
        logScroll.post { logScroll.fullScroll(ScrollView.FOCUS_DOWN) }
    }

    private fun refreshInstanceLabel() {
        instanceText.text = getString(R.string.instance_template, instanceId)
    }

    companion object {
        private const val LOG_TAG = "LifecycleDemo"
        private const val KEY_INSTANCE_ID = "key_instance_id"
        private const val KEY_EVENT_COUNTER = "key_event_counter"
        private const val KEY_LOG_TEXT = "key_log_text"

        private val timeFormat = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault())
        private var nextInstanceId: Int = 1
    }
}

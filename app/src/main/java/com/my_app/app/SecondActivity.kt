package com.my_app.app

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val tvReceived = findViewById<TextView>(R.id.tvReceivedText)
        val text = intent.getStringExtra("EXTRA_TEXT") ?: "Текст не получен"
        tvReceived.text = text
    }
}
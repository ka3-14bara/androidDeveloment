package com.my_app.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.my_app.app.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val context = LocalContext.current
    var inputText by remember { mutableStateOf("") }

    // Валидация номера: разрешены цифры, +, -, пробелы, круглые скобки.
    // Минимум 5 символов, должен содержать хотя бы одну цифру.
    fun isValidPhoneNumber(phone: String): Boolean {
        val trimmed = phone.trim()
        if (trimmed.length < 5) return false
        // Удаляем всё, кроме цифр и знака +
        val digitsPlus = trimmed.replace(Regex("[^\\d+]"), "")
        return digitsPlus.any { it.isDigit() }
    }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                label = { Text("Введите текст или номер") },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (inputText.isBlank()) {
                        Toast.makeText(context, "Введите текст", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    // Явный Intent
                    val intent = Intent(context, SecondActivity::class.java)
                    intent.putExtra("EXTRA_TEXT", inputText)
                    context.startActivity(intent)
                }
            ) {
                Text("Открыть вторую Activity")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    if (inputText.isBlank()) {
                        Toast.makeText(context, "Введите номер телефона", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    if (!isValidPhoneNumber(inputText)) {
                        Toast.makeText(context, "Некорректный номер телефона", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    val uri = Uri.parse("tel:${inputText.trim()}")
                    val intent = Intent(Intent.ACTION_DIAL, uri)
                    context.startActivity(intent)
                }
            ) {
                Text("Позвонить другу")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    if (inputText.isBlank()) {
                        Toast.makeText(context, "Введите текст для отправки", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, inputText)
                    }
                    context.startActivity(Intent.createChooser(intent, "Поделиться через…"))
                }
            ) {
                Text("Поделиться текстом")
            }
        }
    }
}
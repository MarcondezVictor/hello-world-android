package com.example.lifecycle

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// ViewModel para o log nao desaparecer quando a tela roda
class LogViewModel : ViewModel() {
    val logs = mutableStateListOf<String>()
}

class MainActivity : ComponentActivity() {

    private val viewModel: LogViewModel by viewModels()

    private fun addLog(event: String) {
        val time = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())
        val text = "$time – $event"
        viewModel.logs.add(text)
        Log.d("Lifecycle", text)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        addLog("onCreate")

        setContent {
            Column(
                modifier = Modifier
                    .padding(top = 50.dp, start = 16.dp, end = 16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text("Activity Lifecycle")
                for (log in viewModel.logs) {
                    Text(log)
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        addLog("onStart")
    }

    override fun onResume() {
        super.onResume()
        addLog("onResume")
    }

    override fun onPause() {
        super.onPause()
        addLog("onPause")
    }

    override fun onStop() {
        super.onStop()
        addLog("onStop")
    }

    override fun onRestart() {
        super.onRestart()
        addLog("onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        addLog("onDestroy")
    }
}
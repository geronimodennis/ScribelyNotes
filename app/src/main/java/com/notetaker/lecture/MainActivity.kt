package com.notetaker.lecture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.notetaker.lecture.audio.MicState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MicStatusScreen()
                }
            }
        }
    }
}

/**
 * Step 1 screen: microphone indicator, always starting off.
 *
 * Wiring (permission request, session owner, notes, settings) arrives in
 * later steps. The button stays disabled until step 3 so that no capture
 * can start before the session owner exists.
 */
@Composable
fun MicStatusScreen() {
    var micState by remember { mutableStateOf(MicState.Off) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text = "Scribely Notes", style = MaterialTheme.typography.headlineMedium)
        Text(text = "Let your words flow into notes.")
        Text(text = "Local speech recognition powered by Whisper.")
        Spacer(Modifier.height(24.dp))
        Card {
            Text(
                text = "Microphone: ${micState.label}",
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.titleMedium,
            )
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = { /* wired in step 3 */ }, enabled = false) {
            Text("Open mic")
        }
    }
}
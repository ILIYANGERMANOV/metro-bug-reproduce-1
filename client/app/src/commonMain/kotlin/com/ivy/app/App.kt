package com.ivy.app

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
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
import com.ivy.app.di.Platform

@Composable
internal fun App(
  platform: Platform,
) {
  MaterialTheme {
    Surface {
      Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Spacer(Modifier.weight(1f))
        Text("Hello, from ${platform.name}!")
        var counter by remember { mutableStateOf(0) }
        Button(onClick = { counter++ }) {
          Text("Click me: $counter")
        }
        Spacer(Modifier.weight(1f))
      }
    }
  }
}
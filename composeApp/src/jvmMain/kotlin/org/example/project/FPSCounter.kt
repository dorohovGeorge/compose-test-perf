package org.example.project

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.isActive

@Composable
fun FPSCounter(modifier: Modifier = Modifier) {
    var fps by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        var frameCount = 0
        var lastTime = withFrameNanos { it }

        while (isActive) {
            withFrameNanos { now ->
                frameCount++
                val dt = (now - lastTime) / 1e9
                if (dt >= 1.0) {
                    fps = (frameCount / dt).toInt()
                    println("FPS: $fps")
                    frameCount = 0
                    lastTime = now
                }
            }
        }
    }

    Text(
        text = "FPS: $fps",
        modifier = modifier,
        color = Color.Black,
    )
}

package org.example.project

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun VirtualKeyboard() {

    val rows = listOf(
        listOf("1", "2", "3", "4", "5", "6", "7", "8", "9", "0"),
        listOf("Q", "W", "E", "R", "T", "Y", "U", "I", "O", "P"),
        listOf("A", "S", "D", "F", "G", "H", "J", "K", "L"),
        listOf("Z", "X", "C", "V", "B", "N", "M")
    )
    val pressedKeys = remember { mutableStateMapOf<String, Boolean>() }
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .focusRequester(focusRequester)
            .padding(16.dp)
            .focusable()
            .onKeyEvent { event ->
                // Преобразуем keyCode → буква
                println("Letter: ${event.key
                }")
                val letter = event.key.toString().removePrefix("Key: ")

                if (letter.length == 1 && letter[0].isLetterOrDigit() ) {
                    val upper = letter.uppercase()

                    when (event.type) {
                        KeyEventType.KeyDown -> pressedKeys[upper] = true
                        KeyEventType.KeyUp -> pressedKeys[upper] = false
                        else -> {}
                    }
                }
                true
            }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.align(Alignment.Center)
        ) {

            rows.forEach { row ->
                Row(horizontalArrangement = Arrangement.Center) {
                    row.forEach { key ->
                        KeyButton(
                            label = key,
                            isPressed = pressedKeys[key] == true
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
            }
        }
        FPSCounter(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp)
        )
    }
}

@Composable
fun KeyButton(label: String, isPressed: Boolean) {

    // Анимация масштаба
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 1.2f else 1f,
        animationSpec = spring(dampingRatio = 0.5f)
    )

    // Анимация цвета
    val bgColor by animateColorAsState(
        targetValue = if (isPressed) Color(0xFFC9FFC7) else Color(0xFFE0E0E0),
        animationSpec = tween(durationMillis = 150)
    )

    val textColor = if (isPressed) Color.Black else Color.DarkGray

    Box(
        modifier = Modifier
            .padding(4.dp)
            .size(48.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .drawBehind {
                if (!isPressed) {
                    drawRoundRect(
                        color = Color(0x33000000),
                        cornerRadius = CornerRadius(6.dp.toPx())
                    )
                }
            }
            .background(bgColor, shape = RoundedCornerShape(6.dp))
            .focusable(false),
        contentAlignment = Alignment.Center
    ) {

        Text(
            label,
            color = textColor,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}
package com.example.quizatron.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun AnswerOption(
    alternative: String,
    isCorrect: Boolean
) {

    OutlinedButton(
        onClick = {

        },
        modifier = Modifier
            .width(320.dp)
            .height(48.dp),
        shape = RoundedCornerShape(8.dp),
    )
    {
        Text(
            text = alternative,
            modifier = Modifier.fillMaxWidth(),
            color = Color.Black
        )
    }
}
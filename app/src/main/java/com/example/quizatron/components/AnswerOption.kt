package com.example.quizatron.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun AnswerOption(
    alternative: String,
    isCorrect: Boolean,
    onOptionSelected: (Boolean) -> Unit,
) {

    var isSelected by remember(alternative) { mutableStateOf(false) }

    var backgrondColor = when{
        !isSelected -> Color.Transparent
        isCorrect -> Color.Green
        else -> Color.Red

    }


    OutlinedButton(
        onClick = {
            if (!isSelected) {
                isSelected = true
                onOptionSelected(isCorrect)
            }

        },

        modifier = Modifier
            .width(320.dp)
            .height(48.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(backgrondColor)
    )
    {
        Text(
            text = alternative,
            modifier = Modifier.fillMaxWidth(),
            color = Color.Black
        )
    }
}
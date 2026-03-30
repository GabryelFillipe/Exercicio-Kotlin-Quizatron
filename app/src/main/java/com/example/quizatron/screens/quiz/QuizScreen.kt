package com.example.quizatron.screens.quiz

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.quizatron.R
import com.example.quizatron.components.QuestionCard

@Composable
fun QuizScreen(
    modifier: Modifier = Modifier,
    quizScreenViewModel: QuizScreenViewModel,
    navController: NavController,
    name: String
) {

    val question by quizScreenViewModel.currentQuestion
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(253, 147, 211))
            .padding(top = 32.dp),
        verticalArrangement = Arrangement.spacedBy(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.quiz),
            contentDescription = "",
            modifier = Modifier.size(64.dp)
        )
        Row(
            modifier = Modifier
                .width(280.dp)
                .height(48.dp)
                .background(
                    color = Color(111, 215, 163), shape = RoundedCornerShape(8.dp)
                )
                .border(1.dp, Color.Black, shape = RoundedCornerShape(8.dp)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Pergunta ${question.id} de 3",
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
        QuestionCard(question, quizScreenViewModel)
        if (question.id == 3) {
            Button(
                onClick = { navController.navigate(route = "result/${quizScreenViewModel.totalPoints.value}/${name}") },
                modifier = Modifier.width(320.dp),
                border = BorderStroke(1.dp, Color.Black),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(254, 223, 48),
                    contentColor = Color.Black,
                )
            ) { Text("Finalizar Quiz") }
        }
    }
}
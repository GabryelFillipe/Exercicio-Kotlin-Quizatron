package com.example.quizatron.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.quizatron.screens.quiz.Question
import com.example.quizatron.screens.quiz.QuizScreenViewModel


@Composable
fun QuestionCard(
    question: Question,
    quizScreenViewModel: QuizScreenViewModel,
    navController: NavController,
    name: String
) {
    Card(
        elevation = CardDefaults.cardElevation(8.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(Color.White)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(28.dp),
            modifier = Modifier.width(350.dp)
                .height(350.dp)
                .background(Color.White)
                .padding(top = 28.dp)
        ) {
            Text(
                text = question.statement,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
                // Segura as alternativas
            Column(
                modifier = Modifier.fillMaxSize().background(Color.White),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                for(option in question.options){
                    AnswerOption(
                        alternative = option.text,
                        isCorrect = option.isCorrect,
                        onOptionSelected = {
                            if (option.isCorrect) {
                                quizScreenViewModel.addPoint(1)
                            }
                            quizScreenViewModel.nextQuestion(navController = navController, name)
                        }
                    )
                }
            }

        }
    }
}
package com.example.quizatron.screens.quiz

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class Alternative(
    val text: String,
    val isCorrect: Boolean
)

data class Question(
    val id: Int,
    val statement: String, //Enunciado
    val options: List<Alternative>
)

class QuizScreenViewModel : ViewModel() {

    private val questionsList = listOf(
        Question(
            id = 1,
            statement = "Qual pokemon é de fogo?",
            options = listOf(
                Alternative("Moltres", true),
                Alternative("Squirtle", false),
                Alternative("Piplup", false),
                Alternative("Onix", false)
            )
        ),
        Question(
            id = 2,
            statement = "Qual o nome do protagosnita de pokemon?",
            options = listOf(
                Alternative("Misty", false),
                Alternative("Ash", true),
                Alternative("Brock", false),
                Alternative("Zoro", false)
            )
        ),
        Question(
            id = 3,
            statement = "Qual o melhor inicial?",
            options = listOf(
                Alternative("Charmander", false),
                Alternative("Froakie", false),
                Alternative("Mudkip", true),
                Alternative("Sprigatito", false)
            )
        )
    )

    private val _currentQuestion = mutableStateOf(questionsList[0])
    val currentQuestion: State<Question> = _currentQuestion

    private var currentIndex = 0

    private val _totalPointsState = mutableStateOf(0)
    val totalPoints: State<Int> = _totalPointsState
    fun addPoint(point: Int){
        _totalPointsState.value += point
    }
    fun nextQuestion(navController: NavController, name: String) {
        viewModelScope.launch {
            delay(250)

            if (currentIndex < questionsList.size - 1) {
                currentIndex++
                _currentQuestion.value = questionsList[currentIndex]
            } else {
                navController.navigate(route = "result/${totalPoints.value}/${name}")
            }
        }
    }
}
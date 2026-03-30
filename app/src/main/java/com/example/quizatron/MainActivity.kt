package com.example.quizatron

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.quizatron.screens.main.MainScreen
import com.example.quizatron.screens.main.MainScreenViewModel
import com.example.quizatron.screens.quiz.QuizScreen
import com.example.quizatron.screens.quiz.QuizScreenViewModel
import com.example.quizatron.screens.result.ResultScreen
import com.example.quizatron.ui.theme.QuizatronTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuizatronTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()


                    NavHost(
                        navController = navController,
                        startDestination = "main",
                        exitTransition = {
                            slideOutOfContainer(
                                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                                animationSpec = tween(1000)
                            ) + fadeOut(animationSpec = tween(1000))
                        },
                        enterTransition = {
                            slideIntoContainer(
                                towards = AnimatedContentTransitionScope.SlideDirection.Right,
                                animationSpec = tween(1000)
                            ) + fadeIn(animationSpec = tween(500))
                        }
                    ) {
                        composable(
                            route = "main",
                            exitTransition = {
                                slideOutOfContainer(
                                    towards = AnimatedContentTransitionScope.SlideDirection.Up,
                                    animationSpec = tween(1000)
                                )
                            }
                        ) {
                            MainScreen(
                                modifier = Modifier.padding(innerPadding),
                                navController = navController,
                                mainScreenViewModel = MainScreenViewModel()
                            )
                        }
                        composable(
                            route = "quiz/{name}",
                            arguments = listOf(
                                navArgument("name") {
                                    type = NavType.StringType
                                }),
                            exitTransition = {
                                slideOutOfContainer(
                                    towards = AnimatedContentTransitionScope.SlideDirection.Up,
                                    animationSpec = tween(1000)
                                )
                            }
                        ) {

                            val name = it.arguments?.getString("name") ?: "User"

                            QuizScreen(
                                modifier = Modifier.padding(innerPadding),
                                quizScreenViewModel = QuizScreenViewModel(),
                                navController = navController,
                                name = name
                            )
                        }
                        composable(
                            route = "result/{points}/{name}",
                            arguments = listOf(
                                navArgument("points") {
                                    type = NavType.IntType
                                },
                                navArgument("name") {
                                    type = NavType.StringType
                                }),
                            exitTransition = {
                                slideOutOfContainer(
                                    towards = AnimatedContentTransitionScope.SlideDirection.Up,
                                    animationSpec = tween(1000)
                                )
                            }
                        ) {

                            val points = it.arguments?.getInt("points") ?: 0
                            val name = it.arguments?.getString("name") ?: "User"


                            ResultScreen(
                                modifier = Modifier.padding(innerPadding),
                                navController = navController,
                                points = points,
                                name = name
                            )


                        }
                    }


                }
            }
        }
    }
}


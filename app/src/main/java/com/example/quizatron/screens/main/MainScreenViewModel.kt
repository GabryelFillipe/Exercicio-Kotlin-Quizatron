package com.example.quizatron.screens.main

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class MainScreenViewModel : ViewModel() {
    private val _name = mutableStateOf("")
    val name: State<String> = _name

    fun updateName(newName: String) {
        _name.value = newName
    }
}
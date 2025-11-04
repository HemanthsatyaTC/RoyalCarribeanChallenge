package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import com.example.myapplication.states.StatesUI
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class ScreenViewModel: ViewModel() {

    private val _screenState = MutableStateFlow(StatesUI.FIRST)

    val screenState : StateFlow<StatesUI> = _screenState

    val text = "A very long text that should scroll"

    fun onForward(){
        _screenState.update { StatesUI.SECOND }
    }

    fun onBackward(){
        _screenState.update { StatesUI.FIRST }
    }
}
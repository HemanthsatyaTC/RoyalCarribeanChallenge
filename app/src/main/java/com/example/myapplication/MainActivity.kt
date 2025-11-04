package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.states.StatesUI
import com.example.myapplication.ui.screen.TwoWidgetScreen
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.viewmodel.ScreenViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface (modifier = Modifier
                    .fillMaxSize()
                ) {
                    ScreenFlow()
                }
            }
        }
    }
}

@Composable
fun ScreenFlow(
    screenViewModel: ScreenViewModel = viewModel()
){

    val currentScreen by screenViewModel.screenState.collectAsState()
    
    when (currentScreen){
        StatesUI.FIRST -> TwoWidgetScreen(
            buttonText = "Forward",
            scrollText = "A very long text that should scroll",
            onNavigate = { screenViewModel.onForward() },
        )
        StatesUI.SECOND -> TwoWidgetScreen(
            buttonText = "Backward" ,
            scrollText = "A very long text that should scroll",
            onNavigate = {screenViewModel.onBackward()}
        )
    }


}


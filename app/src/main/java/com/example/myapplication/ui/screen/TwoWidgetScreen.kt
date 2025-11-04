package com.example.myapplication.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.rememberScrollableState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun TwoWidgetScreen(
    buttonText: String,
    scrollText: String,
    onNavigate: () -> Unit
){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Cyan)
    ) {
        Column (
            modifier = Modifier
                .fillMaxSize()
        ) {
            Box(modifier = Modifier
                .height(140.dp)
                .fillMaxWidth()
                .background(Color.Green)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
        ) {

            if (buttonText == "Forward"){
                Spacer(modifier = Modifier.height(70.dp))
            }

            Box(modifier = Modifier
                .padding(16.dp, 16.dp, 16.dp)
                .fillMaxWidth()
                .height(108.dp)
                .background((Color.Magenta), RoundedCornerShape(16.dp))

            )
            Box(modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
                .weight(1f)
                .background((Color.Yellow), RoundedCornerShape(16.dp))

            ){
                Column {
                    Text(
                        text = scrollText
                    )
                }
            }
        }

        FloatingActionButton(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            onClick = onNavigate
        ) {
            Text(
                text = buttonText
            )
        }
    }
}

@Preview
@Composable
fun TwoWidgetPreview(){
    TwoWidgetScreen(
        buttonText = "forward",
        scrollText = "A very long text",
        onNavigate = {}
    )
}
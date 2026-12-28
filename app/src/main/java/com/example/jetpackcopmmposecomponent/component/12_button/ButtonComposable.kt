package com.example.jetpackcopmmposecomponent.component.ButtonComposable

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.TextButton
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import com.example.jetpackcopmmposecomponent.R


@Composable
fun ButtonComposable() {

    Button(
        onClick = {},
        modifier = Modifier
            .padding(20.dp)
        //.fillMaxWidth()
        ,
        //enabled = false,
        // shape = RoundedCornerShape(5.dp)
        // shape = RectangleShape
        //shape = CircleShape
        shape = RoundedCornerShape(topStart = 0.dp, topEnd = 20.dp, bottomStart = 20.dp),
        colors = ButtonDefaults.buttonColors().copy(
            containerColor = Color.Blue,
            contentColor = Color.White
        ),
        //  border = BorderStroke(2.dp, Color.Gray)
        border = BorderStroke(
            2.dp,
            Brush.horizontalGradient(listOf(colorResource(R.color.primary_color), Color.Green, Color.Red))
        ),
        // border = BorderStroke(2.dp, Brush.linearGradient(listOf(Color.Magenta, Color.Green, Color.Red)))
        // border = BorderStroke(2.dp, Brush.sweepGradient(listOf(Color.Magenta, Color.Green, Color.Red))),
        contentPadding = PaddingValues(vertical = 40.dp, horizontal = 40.dp)
    ) {
        Text(
            text = "Yes"
        )
    }
}

@Composable
fun ButtonExample() {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(26.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        FilledButtonExample()
        FilledTonalButtonExample()
        ElevatedButtonExample()
        OutlinedButtonExample()
        TextButtonExample()

    }

}

@Composable
fun FilledButtonExample() {

    Button(
        onClick = {
        }
    ) {
        Text(text = "Filled")
    }
}

@Composable
fun FilledTonalButtonExample() {

    FilledTonalButton(onClick = {}) {
        Text(text = "Tonal")
    }
}

@Composable
fun OutlinedButtonExample() {
    OutlinedButton(onClick = {}) {
        Text(text = "Outlined")
    }

}

@Composable
fun ElevatedButtonExample() {
    ElevatedButton(
        onClick = {}
    ) {
        Text(text = "Elevated")
    }

}

@Composable
fun TextButtonExample() {

    TextButton(onClick = {}) {
        Text(text = "Text Button")
    }
}
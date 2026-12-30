@file:Suppress("DEPRECATION")

package com.example.jetpackcopmmposecomponent.component.SpannableText

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.text.ClickableText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration

@Composable
fun SpannableTextLayout() {

    val context = LocalContext.current

    val text2 = buildAnnotatedString {
        append("Please accept the ")

        pushStringAnnotation(tag = "terms", annotation = "terms")
        pushStyle(
            style = SpanStyle(
                color = Color.Red,
                textDecoration = TextDecoration.Underline
            )
        )
        append("terms")
        pop()

        append(" and ")

        pushStringAnnotation(tag = "Privacy", annotation = "Privacy Policy")
        pushStyle(
            style = SpanStyle(
                color = Color.Red,
                textDecoration = TextDecoration.Underline
            )
        )
        append("Privacy Policy")
        pop()
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ClickableText(
            text = text2,
            onClick = { offset ->
                text2.getStringAnnotations(tag = "terms", start = offset, end = offset)
                    .firstOrNull()?.let {
                        Toast.makeText(context, "Terms Clicked", Toast.LENGTH_SHORT).show()
                    }

                text2.getStringAnnotations(tag = "Privacy", start = offset, end = offset)
                    .firstOrNull()?.let {
                        Toast.makeText(context, "Privacy Policy Clicked", Toast.LENGTH_SHORT).show()
                    }
            }
        )
    }
}

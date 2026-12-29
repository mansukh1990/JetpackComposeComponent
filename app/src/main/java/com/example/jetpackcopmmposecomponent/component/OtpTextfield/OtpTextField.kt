package com.example.jetpackcopmmposecomponent.component.OtpTextfield

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OtpTextField(
    otpLength: Int = 6,
    onOtpComplete: (String) -> Unit = {}
) {
    val otpValues = remember { mutableStateListOf(*Array(otpLength) { "" }) }
    val focusRequesters = remember { List(otpLength) { FocusRequester() } }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(otpLength) { index ->
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .border(
                            width = 2.dp,
                            color = if (otpValues[index].isNotEmpty()) Color.Black else Color.Gray,
                            shape = RoundedCornerShape(4.dp)
                        )
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    BasicTextField(
                        value = otpValues[index],
                        onValueChange = { newValue ->
                            val digitsOnly = newValue.filter { it.isDigit() }
                            if (digitsOnly.isNotEmpty()) {
                                if (digitsOnly.length > 1) {
                                    // Handle pasting multiple digits
                                    for (i in digitsOnly.indices) {
                                        if (index + i < otpLength) {
                                            otpValues[index + i] = digitsOnly[i].toString()
                                        }
                                    }
                                    val nextIndex = (index + digitsOnly.length).coerceAtMost(otpLength - 1)
                                    focusRequesters[nextIndex].requestFocus()
                                } else {
                                    // Replace value at current position
                                    otpValues[index] = digitsOnly.last().toString()
                                    if (index < otpLength - 1) {
                                        focusRequesters[index + 1].requestFocus()
                                    }
                                }
                            } else {
                                // Clear value at current position
                                otpValues[index] = ""
                            }

                            val fullOtp = otpValues.joinToString("")
                            if (fullOtp.length == otpLength) {
                                onOtpComplete(fullOtp)
                            }
                        },
                        modifier = Modifier
                            .focusRequester(focusRequesters[index])
                            .onKeyEvent { keyEvent ->
                                if (keyEvent.type == KeyEventType.KeyDown && keyEvent.key == Key.Backspace) {
                                    if (otpValues[index].isEmpty() && index > 0) {
                                        otpValues[index - 1] = ""
                                        focusRequesters[index - 1].requestFocus()
                                        return@onKeyEvent true
                                    }
                                }
                                false
                            },
                        textStyle = TextStyle(
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black,
                            textAlign = TextAlign.Center
                        ),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = if (index == otpLength - 1) ImeAction.Done else ImeAction.Next
                        )
                    )
                }
            }
        }
    }
}

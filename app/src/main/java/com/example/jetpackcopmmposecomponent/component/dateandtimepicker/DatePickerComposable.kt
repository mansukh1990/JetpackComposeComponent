package com.example.jetpackcopmmposecomponent.component.dateandtimepicker

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DisplayMode
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import java.time.LocalDateTime

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DatePickerComposable() {

    val dataTime = LocalDateTime.now()

    val datePickerState = rememberDatePickerState(
        yearRange = 1947..2026,
        initialSelectedDateMillis = dataTime.toMills(),
        initialDisplayMode = DisplayMode.Picker,
        initialDisplayedMonthMillis = null

    )
    DatePicker(state = datePickerState)
}
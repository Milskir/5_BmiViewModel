package com.example.bmiviewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {
    var height by mutableStateOf("")
    var weight by mutableStateOf("")
    val bmi: Double
        get() {
            val heightValue = height.toDoubleOrNull() ?: 0.0
            val weightValue = weight.toDoubleOrNull() ?: 0.0

            return if (heightValue > 0 && weightValue > 0) {
                weightValue / (heightValue * heightValue)
            } else {
                0.0
            }
        }
}
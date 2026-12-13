package com.example.bmi.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class BmiViewModel: ViewModel() {
    var heightInput by mutableStateOf("")
       private set
    var weightInput by mutableStateOf("")
        private set
    fun updateHeight(value: String) {
        heightInput=value.replace(',', '.')
    }
    fun updateWeight(value: String) {
        weightInput=value.replace(',', '.')
    }

    val bmi:Float
        get() {
            val height = heightInput.toFloatOrNull() ?: 0f
            val weight = weightInput.toFloatOrNull() ?: 0f

            return if (weight > 0 && height > 0) {
                weight / (height*height)
            } else {
                0f
            }
        }
    val bmiFormatted: String
        get() = DecimalFormat("0.00").format(bmi)

}


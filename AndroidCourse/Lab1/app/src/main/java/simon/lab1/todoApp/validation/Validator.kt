package simon.lab1.todoApp.validation

import androidx.compose.runtime.MutableState

fun validateTitle (text: String, charMin: Int, charMax: Int): Boolean {
    return(text.length !in charMin..charMax)
}
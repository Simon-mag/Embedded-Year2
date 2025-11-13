package simon.lab1.todoApp.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class TodoCard(
    val id: Int,
    var title: String,
    var content: String,
    var initialChecked: Boolean = false,
) {
    var checked by mutableStateOf(initialChecked)
}
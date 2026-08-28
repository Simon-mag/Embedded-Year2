package simon.lab1.todoApp.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class TodoCard(
    val id: Int,
    title: String,
    content: String,
    initialChecked: Boolean = false,
) {
    var checked by mutableStateOf(initialChecked)
    var content by mutableStateOf(content)
    var title by mutableStateOf(title)
}
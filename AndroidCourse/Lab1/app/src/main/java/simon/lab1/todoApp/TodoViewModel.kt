package simon.lab1.todoApp

import androidx.lifecycle.ViewModel
import simon.lab1.todoApp.ui.components.NoteCard
import simon.lab1.todoApp.data.*

class TodoViewModel: ViewModel() {
    private val _todos: List<NoteCard> = { null } as List<NoteCard>
    val todos: List<NoteCard> get() = _todos

    fun removeTodo(todo: NoteCard){
        todos.remove(todo)
    }
}

private fun getNotes(){}
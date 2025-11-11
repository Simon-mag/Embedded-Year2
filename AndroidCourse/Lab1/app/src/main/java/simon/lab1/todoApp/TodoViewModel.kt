package simon.lab1.todoApp

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.toMutableStateList
import simon.lab1.todoApp.data.*

class TodoViewModel: ViewModel() {
    private val _todos = getTodoCards().toMutableStateList()
    val todos: List<TodoCard> get() = _todos


    fun updateCheck(todo: TodoCard, checked: Boolean){
        _todos.find { it.id == todo.id }?.let { todo ->
            todo.checked = checked
        }
    }
    fun removeTodo(todo: TodoCard){
        _todos.remove(todo)
    }
}

private fun getTodoCards(): List<TodoCard> {
    return List(30) { i -> TodoCard(i,"Task # $i") }
}
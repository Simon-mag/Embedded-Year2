package simon.lab1.todoApp

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.toMutableStateList
import simon.lab1.todoApp.data.*

class TodoViewModel: ViewModel() {
    private val _todos = getTodoCards().toMutableStateList()
    val todos: List<TodoCard> get() = _todos

    fun createTodo(title: String, content: String): TodoCard {
        val newId = (_todos.maxOfOrNull { it.id } ?: 0) + 1
        val newTodo = TodoCard(
            id = newId,
            title = title,
            content = content,
            initialChecked = false
        )
        _todos.add(newTodo)
        return newTodo
    }
    fun updateCheck(todo: TodoCard, checked: Boolean){
        _todos.find { it.id == todo.id }?.let { todo ->
            todo.checked = checked
        }
    }
    fun saveTodo(todo: TodoCard, title: String, content: String){
        _todos.find { it.id == todo.id }?.let { todo ->
            todo.title = title
            todo.content = content
        }
    }
    fun getTodoById(id: Int): TodoCard? {
        return _todos.find { it.id == id }
    }
    fun removeTodo(todo: TodoCard){
        _todos.remove(todo)
    }
}

private fun getTodoCards(): List<TodoCard> {
    return List(0) { i ->
        TodoCard(
            i,
            "",
            content = ""
        )
    }
}
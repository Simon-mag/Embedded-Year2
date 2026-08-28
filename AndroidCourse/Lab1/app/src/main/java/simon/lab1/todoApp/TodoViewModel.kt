package simon.lab1.todoApp

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import simon.lab1.todoApp.data.*

class TodoViewModel: ViewModel() {
    private val _todos = mutableStateListOf<TodoCard>()
    val todos: List<TodoCard> get() = _todos

    fun createTodo(title: String, content: String): TodoCard {
        val newId = (_todos.maxOfOrNull { it.id } ?: 0) + 1
        val newTodo = TodoCard(newId, title, content)
        _todos.add(newTodo)
        return newTodo
    }
    fun updateCheck(todo: TodoCard, checked: Boolean){
        getTodoById(todo.id)?.let { todo ->
            todo.checked = checked
        }
    }
    fun saveTodo(todo: TodoCard, title: String, content: String){
        getTodoById(todo.id)?.let { todo ->
            todo.title = title
            todo.content = content
        }
    }
    fun getTodoById(id: Int): TodoCard? { return _todos.find { it.id == id } }
    fun removeTodo(todo: TodoCard){ _todos.remove(todo) }
}
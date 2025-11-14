package simon.lab1.todoApp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import simon.lab1.todoApp.data.TodoCard


@Composable
fun TodoCardList(
    onViewClick: (TodoCard) -> Unit,
    onCheckedTodo: (TodoCard, Boolean) -> Unit,
    modifier: Modifier = Modifier,
    todos: List<TodoCard>
){
    LazyColumn(
        contentPadding = PaddingValues(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
    ){
        items(
            items = todos,
            key = { todo -> todo.id }
        ){ todo ->
            TodoCardItem(
                title = todo.title,
                checked = todo.checked,
                onViewClick = { onViewClick(todo) },
                onCheckedTodo = { onCheckedTodo(todo, it) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

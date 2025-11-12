package simon.lab1.todoApp.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import simon.lab1.todoApp.theme.Lab1TodoAppTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import simon.lab1.todoApp.TodoViewModel
import simon.lab1.todoApp.data.TodoCard
import simon.lab1.todoApp.ui.components.BottomBar
import simon.lab1.todoApp.ui.components.TitleBar
import simon.lab1.todoApp.ui.components.TodoCardList


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onViewClick: (TodoCard) -> Unit,
    todoViewModel: TodoViewModel = viewModel()
) {
    Lab1TodoAppTheme {
        Scaffold(
            modifier = modifier,
            topBar = { TitleBar(
                title = "My Todo List" // Add String resource
            )
            },
            bottomBar = { BottomBar(
                onNewTodoClick = {},
                icon = Icons.Default.Add, // Add image vector resource
                contentDescription = "Add" // Add String resource
            ) }

        ) { innerPadding ->
            TodoCardList(
                todos = todoViewModel.todos,
                onCheckedTodo = {todo, checked ->
                    todoViewModel.updateCheck(todo,checked)
                },
                onViewClick = {todo -> onViewClick},
                modifier = modifier.padding(innerPadding)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = false)
@Composable
fun MyHomePagePreview(){
    Lab1TodoAppTheme {
        HomeScreen(
            onViewClick = {}
        )
    }
}
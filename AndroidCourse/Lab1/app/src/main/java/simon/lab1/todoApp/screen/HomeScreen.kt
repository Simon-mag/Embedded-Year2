package simon.lab1.todoApp.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import simon.lab1.todoApp.theme.Lab1TodoAppTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import simon.lab1.todoApp.R
import simon.lab1.todoApp.TodoViewModel
import simon.lab1.todoApp.data.TodoCard
import simon.lab1.todoApp.ui.components.HomeBottomBar
import simon.lab1.todoApp.ui.components.TitleBar
import simon.lab1.todoApp.ui.components.TodoCardList


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onViewClick: (TodoCard) -> Unit,
    onNewTodoClick: () -> Unit,
    todoViewModel: TodoViewModel
) {
    Lab1TodoAppTheme {
        Scaffold(
            modifier = modifier,
            topBar = { TitleBar(
                title = stringResource(R.string.app_title)
            )
            },
            bottomBar = { HomeBottomBar(
                onNewTodoClick = onNewTodoClick,
            ) }

        ) { innerPadding ->
            TodoCardList(
                todos = todoViewModel.todos,
                onCheckedTodo = {todo, checked ->
                    todoViewModel.updateCheck(todo,checked)
                },
                onViewClick = {todo ->
                    onViewClick(todo)
                },
                modifier = modifier.padding(innerPadding)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = false)
@Composable
fun MyHomePagePreview(){
    HomeScreen(
        onViewClick = {},
        onNewTodoClick = {},
        todoViewModel = viewModel()
    )
}
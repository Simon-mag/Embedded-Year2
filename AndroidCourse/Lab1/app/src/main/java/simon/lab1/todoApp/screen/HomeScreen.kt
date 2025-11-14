package simon.lab1.todoApp.screen

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import simon.lab1.todoApp.R
import simon.lab1.todoApp.TodoViewModel
import simon.lab1.todoApp.data.TodoCard
import simon.lab1.todoApp.theme.Lab1TodoAppTheme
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
            modifier = modifier.padding(bottom = 0.dp),
            topBar = { TitleBar(
                title = stringResource(R.string.app_title)
            )
            },
            bottomBar = { HomeBottomBar(
                onNewTodoClick = onNewTodoClick,
                modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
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
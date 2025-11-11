package simon.lab1.todoApp.screen

import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import simon.lab1.todoApp.theme.Lab1TodoAppTheme


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,

) {
    Lab1TodoAppTheme {
        Scaffold(
            modifier = modifier,
            topBar = {},
            floatingActionButton = {},
            floatingActionButtonPosition = FabPosition.End,

        ) {
            TodoList()Todo
        }
    }
}
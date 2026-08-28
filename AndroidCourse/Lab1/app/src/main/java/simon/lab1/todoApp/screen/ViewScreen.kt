package simon.lab1.todoApp.screen

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import simon.lab1.todoApp.TodoViewModel
import simon.lab1.todoApp.data.TodoCard
import simon.lab1.todoApp.ui.alerts.ConfirmDeleteDialog
import simon.lab1.todoApp.ui.components.DisplayContent
import simon.lab1.todoApp.ui.components.TitleBar
import simon.lab1.todoApp.ui.components.ViewBottomBar


@Composable
fun ViewScreen(
    modifier: Modifier = Modifier,
    todo: TodoCard,
    onConfirmClick: () -> Unit,
    onEditClick: () -> Unit,
    todoViewModel: TodoViewModel
){
    var showDeleteDialog by rememberSaveable {mutableStateOf(false)}

    Scaffold(
        topBar = { TitleBar(todo.title) },
        bottomBar = { ViewBottomBar(
            onDeleteClick = {
                showDeleteDialog = true
            },
            onEditClick = {
                onEditClick()
            },
            modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
        ) }
    ) { innerPadding ->
        Surface(modifier = modifier.padding(innerPadding)){
            DisplayContent(todo.content)
        }
        if(showDeleteDialog){
            ConfirmDeleteDialog(
                onConfirm = {
                    todoViewModel.removeTodo(todo)
                    onConfirmClick()
                },
                onDismiss = {
                    showDeleteDialog = false
                }
            )
        }
    }
}


@Preview
@Composable
fun MyViewScreenPreview(){
    ViewScreen(
        todo = TodoCard(
            id = 4,
            title = "My todo task title",
            content = "Hej testing content contentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontentcontent from preview",
            initialChecked = false
        ),
        todoViewModel = viewModel(),
        onConfirmClick = {},
        onEditClick = {}
    )
}
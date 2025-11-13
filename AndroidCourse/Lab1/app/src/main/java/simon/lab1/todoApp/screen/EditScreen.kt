package simon.lab1.todoApp.screen

import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import simon.lab1.todoApp.TodoViewModel
import simon.lab1.todoApp.data.TodoCard
import simon.lab1.todoApp.ui.alerts.InputErrorDialog
import simon.lab1.todoApp.ui.components.ContentTextField
import simon.lab1.todoApp.ui.components.EditBottomBar
import simon.lab1.todoApp.ui.components.TitleBar
import simon.lab1.todoApp.ui.components.TitleTextField

@Composable
fun EditScreen(
    modifier: Modifier = Modifier,
    onSaveClick: (TodoCard) -> Unit,
    todo: TodoCard,
    todoViewModel: TodoViewModel
){
    var title by rememberSaveable { mutableStateOf(todo.title) }
    var content by rememberSaveable { mutableStateOf(todo.content) }
    var isTitleError by rememberSaveable{mutableStateOf(false)}
    var isContentError by rememberSaveable{mutableStateOf(false)}
    var showErrorDialog by rememberSaveable{mutableStateOf(false)}

    Scaffold(
        modifier = modifier,
        topBar = { TitleBar(
            title = "Edit Todo Task"
        )},
        bottomBar = { EditBottomBar(
                onSaveClick = {
                    if(!isTitleError && !isContentError){
                        todoViewModel.saveTodo(todo,title,content)
                        onSaveClick(todo)
                    }
                    else {
                        showErrorDialog = true
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(Modifier.height(16.dp))
            TitleTextField(
                title = title,
                isError = isTitleError,
                onTextChange = {title = it},
                onIsError = {isTitleError = it}
            )
            Spacer(Modifier.height(16.dp))
            ContentTextField(
                content = content,
                isError = isContentError,
                onTextChange = {content = it},
                onIsError = {isContentError = it}
            )
        }
        if(showErrorDialog)
            InputErrorDialog(onDismiss = {showErrorDialog = false})
    }
}





@Preview
@Composable
fun MyEditScreenPreview(){
    EditScreen(
        todo = TodoCard(
            id = 4,
            title = "My todo task title",
            content = "Hej testing content from preview",
            initialChecked = false
        ),
        onSaveClick = {}
    )
}
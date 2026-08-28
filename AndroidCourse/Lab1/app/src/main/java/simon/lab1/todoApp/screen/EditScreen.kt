package simon.lab1.todoApp.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import simon.lab1.todoApp.R
import simon.lab1.todoApp.data.TodoCard
import simon.lab1.todoApp.ui.alerts.InputErrorDialog
import simon.lab1.todoApp.ui.components.ContentTextField
import simon.lab1.todoApp.ui.components.EditBottomBar
import simon.lab1.todoApp.ui.components.TitleBar
import simon.lab1.todoApp.ui.components.TitleTextField

@Composable
fun EditScreen(
    modifier: Modifier = Modifier,
    onSaveClick: (String, String) -> Unit,
    todo: TodoCard?,
){
    val initialTitle = todo?.title ?: ""
    val initialContent = todo?.content ?: ""

    var title by rememberSaveable { mutableStateOf(initialTitle) }
    var content by rememberSaveable { mutableStateOf(initialContent) }
    var isTitleError by rememberSaveable{mutableStateOf(false)}
    var isContentError by rememberSaveable{mutableStateOf(false)}
    var showErrorDialog by rememberSaveable{mutableStateOf(false)}

    Scaffold(
        modifier = modifier,
        topBar = { TitleBar(
            title = stringResource(R.string.edit_task)
        )},
        bottomBar = { EditBottomBar(
                onSaveClick = {
                    if(isTitleError || isContentError || title.isEmpty())
                        showErrorDialog = true
                    else
                        onSaveClick(title,content)
                },
                modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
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
        onSaveClick = {title, content ->},
    )
}
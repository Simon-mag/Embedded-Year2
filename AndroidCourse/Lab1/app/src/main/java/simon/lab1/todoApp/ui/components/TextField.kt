package simon.lab1.todoApp.ui.components

import android.R.attr.label
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.maxTextLength
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import simon.lab1.todoApp.data.TodoCard


@Composable
fun ContentTextField(
    todo: TodoCard
){
    var text by rememberSaveable{mutableStateOf(todo.content)}
    var isError by rememberSaveable{mutableStateOf(false)}

    LaunchedEffect(text) {
        isError = validateContent(text)
    }

    TextField(
        value = text,
        onValueChange = {newText ->
            text = newText
        },
        label = { Text("Content") },// Add string resource
        isError = isError,
        supportingText = {
            Row {
                if (isError) Text("Too many characters") // Add string resource
                Spacer(Modifier.weight(1f))
                Text("${text.length}/${contentCharMax}", color = MaterialTheme.colorScheme.background)
            }
        },
        modifier = Modifier.height(textFieldHeight)

    )
}

@Composable
fun TitleTextField(
    todo: TodoCard
){
    var text by rememberSaveable { mutableStateOf(todo.title) }
    var isError by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(text) {
        isError = validateTitle(text)
    }

    TextField(
        value = text,
        onValueChange = { newText ->
            text = newText
        },
        label = { Text("Title") }, // Add string resource
        isError = isError,
        singleLine = true,
        supportingText = {
            Row {
                if (isError) Text("Title must be $titleCharMin-$titleCharMax characters")
                Spacer(Modifier.weight(1f))
                Text("${text.length}/$titleCharMax", color = MaterialTheme.colorScheme.background)
            }
        },
        modifier = Modifier.height(80.dp)
    )
}

private fun validateTitle (text: String): Boolean {
    return(text.length !in titleCharMin..titleCharMax)
}
private fun validateContent(text: String): Boolean {
    return (text.length > contentCharMax)
}


private val textFieldHeight = 200.dp
private const val titleCharMin = 3
private const val titleCharMax = 40
private const val contentCharMax = 200



@Preview
@Composable
fun MyTitleFieldPreview(){
    TitleTextField(
        TodoCard(
            id = 3,
            title = "Title",
            content = "Hej testing from preview",
            initialChecked = false
        )
    )
}

@Preview
@Composable
fun MyTextFieldPreview(){
    ContentTextField(
        TodoCard(
            id = 4,
            title = "Content",
            content = "Hej testing content from preview",
            initialChecked = false
        )
    )
}
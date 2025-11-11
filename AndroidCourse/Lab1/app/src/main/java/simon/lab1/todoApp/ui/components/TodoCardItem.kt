package simon.lab1.todoApp.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import simon.lab1.todoApp.data.TodoCard
import simon.lab1.todoApp.theme.Lab1TodoAppTheme


@Composable
fun TodoCardItem(
    title: String,
    checked: Boolean,
    onCheckedTodo: (Boolean) -> Unit,
    onViewClick: (TodoCard) -> Unit,
    modifier: Modifier = Modifier,
){
    Card(
        colors = CardDefaults.cardColors(
            MaterialTheme.colorScheme.onPrimary
        ),
        modifier = modifier.clickable { onViewClick }
    ) {
        Row(
            modifier = modifier.height(64.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                modifier = modifier
                    .weight(1f)
                    .padding(start = 16.dp),
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold
                )
            )
            Checkbox(
                checked = checked,
                onCheckedChange = onCheckedTodo
            )
        }
    }
}

@Preview(device = "spec:parent=pixel_5,orientation=landscape", showBackground = true, showSystemUi = false,
)
@Composable
fun TodoCardPreview(){
    Lab1TodoAppTheme {
        TodoCardItem(
            title = "Title of todo task",
            checked = true,
            onCheckedTodo = {},
            onViewClick = {},
        )
    }
}
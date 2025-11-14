package simon.lab1.todoApp.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DisplayContent(
    content: String
){
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 8.dp),
        color = MaterialTheme.colorScheme.onPrimary,
    ){
        Text(
            text = content,
            modifier = Modifier.padding(16.dp),
            fontFamily = FontFamily.Default,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview
@Composable
fun MyDisplayContentPreview(){
    DisplayContent("Here is a string testing the surface card that going to dis all of the content inside of a todo item")

}
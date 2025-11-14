package simon.lab1.todoApp.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun TitleBar(
    title: String
){
    Surface(
        modifier = Modifier
            .height(TitleBarHeight)
            .padding(16.dp)
            .fillMaxWidth(),
        //color = MaterialTheme.colorScheme.background
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.displaySmall
                .copy(fontWeight = FontWeight.ExtraBold),
                fontFamily = FontFamily.Serif
            )
        }
    }
}


private val TitleBarHeight = 86.dp

@Preview
@Composable
fun MyTitlebarPreview(){
    TitleBar("My todo List")
}

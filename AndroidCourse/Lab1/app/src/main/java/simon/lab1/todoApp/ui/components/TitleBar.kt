package simon.lab1.todoApp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import androidx.core.content.pm.ShortcutInfoCompat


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

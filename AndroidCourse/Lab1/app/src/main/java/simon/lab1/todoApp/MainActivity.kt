package simon.lab1.todoApp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import simon.lab1.todoApp.data.TodoCard
import simon.lab1.todoApp.screen.EditScreen
import simon.lab1.todoApp.screen.HomeScreen
import simon.lab1.todoApp.screen.ViewScreen
import simon.lab1.todoApp.theme.Lab1TodoAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab1TodoAppTheme {
                ViewScreen(
                    todo = TodoCard(
                        id = 4,
                        title = "My todo task title",
                        content = "Hej testing content from preview",
                        initialChecked = false
                    ),
                )
            }
        }
    }
}

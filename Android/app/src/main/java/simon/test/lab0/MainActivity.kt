package simon.test.lab0

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import simon.test.lab0.ui.theme.Lab0Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab0Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android course",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    var sliderPosition by rememberSaveable{ mutableFloatStateOf(0f) }
   // var sliderPosition = 0.0f;

    Column(modifier = modifier){
        Text(text = "%.2f".format(sliderPosition))
        Slider(value = sliderPosition, onValueChange = {sliderPosition = it})
    }

    Column (modifier = modifier) {
        Text(
            text = "Hello $name!",
        )
        Text(
            text = "Hello again",
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lab0Theme {
        Greeting("Android")
    }
}
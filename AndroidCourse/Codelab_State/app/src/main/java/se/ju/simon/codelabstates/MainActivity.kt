package se.ju.simon.codelabstates

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import se.ju.simon.codelabstates.ui.theme.CodelabStatesTheme
import androidx.compose.runtime.saveable.rememberSaveable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CodelabStatesTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WellnessScreen()
                }
            }
        }
    }
}


@Composable
fun WaterCounter(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(16.dp)
    ) {
        var count by rememberSaveable { mutableIntStateOf(0)}
        if(count > 0){
            Text("You have had $count glasses")
        }
        Button(onClick = {count++}, Modifier.padding(top = 8.dp), enabled = count < 10) {
            Text("Add one")
        }
    }
}
@Composable
fun StatefulCounter(modifier: Modifier = Modifier){
    var count by rememberSaveable {mutableIntStateOf(0)}
    StateLessCounter(count, {count++},modifier)
}

@Composable
fun StateLessCounter(
    count: Int,
    onIncrement: () -> Unit,
    modifier: Modifier = Modifier
){
    Column(modifier = modifier.padding(16.dp)) {
        if(count > 0)
            Text("You have had $count glasses")
    }
    Button(onClick = onIncrement, Modifier.padding(top = 8.dp), enabled = count < 10){
        Text("Add one")
    }
}




@Composable
fun WaterCounterTemp(
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(16.dp)) {
        var count by remember { mutableIntStateOf(0) }

        if(count > 0) {
            var showTask by remember { mutableStateOf(true) }
            if(showTask) {
                WellnessTaskItem(
                    taskName = "Have you taken a 15 min walk today?",
                    onClose = {}
                )
            }
            Text(text = "Number of glasses: $count", modifier.padding(start = 16.dp))
        }

        Row(modifier = modifier.padding(all = 16.dp)) {
            Button(
                onClick = { count++ },
                Modifier.padding(top = 8.dp, end = 8.dp),
                enabled = count < 10
            ) {
                Text("Add one")
            }

            Button(
                onClick = {count = 0},
                Modifier.padding(top = 8.dp),
            ) {
                Text("Clear water count")
            }
        }
    }
}


@Composable
fun WellnessTaskItem(
    taskName: String, onClose: () -> Unit, modifier: Modifier = Modifier
){
    var checkedState by rememberSaveable {mutableStateOf(false)}

    WellnessTaskItem(
        taskName = taskName,
        checked = checkedState,
        onClose = {},
        onCheckedChange = { newValue -> checkedState = newValue},
        modifier = modifier
    )
}
@Composable
fun WellnessTaskItem(
    taskName: String,
    onClose: () -> Unit,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
){
    Row(
        modifier = modifier, verticalAlignment = Alignment.CenterVertically
    ){
        Text(
            modifier = Modifier.weight(1f).padding(start = 16.dp),
            text = taskName
        )
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange
        )

        IconButton(onClick = onClose){
            Icon(Icons.Filled.Close, contentDescription = "Close")
        }
    }
}







@Preview(showBackground = true)
@Composable
fun WellnessPreview() {
    CodelabStatesTheme {
        WellnessScreen()
    }
}
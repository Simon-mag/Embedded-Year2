package simon.lab1.todoApp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import simon.lab1.todoApp.R


@Composable
fun EditBottomBar(
    modifier: Modifier = Modifier,
    onSaveClick: () -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(bottomBarHeight)
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.CenterEnd
    ) {
        FloatingActionButton(
            onClick = onSaveClick,
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            elevation = FloatingActionButtonDefaults.bottomAppBarFabElevation(),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Save,
                contentDescription = stringResource(R.string.save)
            )
        }
    }
}

@Composable
fun ViewBottomBar(
    modifier: Modifier = Modifier,
    onDeleteClick: () -> Unit,
    onEditClick: () -> Unit
){
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(bottomBarHeight)
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.Center
    ) {
        Row {
            FloatingActionButton(
                onClick = onDeleteClick,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                elevation = FloatingActionButtonDefaults.bottomAppBarFabElevation(),
                modifier = Modifier.padding(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = stringResource(R.string.delete)
                )
            }
            Spacer(modifier = modifier.padding(horizontal = 50.dp))

            FloatingActionButton(
                onClick = onEditClick,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                elevation = FloatingActionButtonDefaults.bottomAppBarFabElevation(),
                modifier = Modifier.padding(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.EditNote,
                    contentDescription = stringResource(R.string.edit)
                )
            }
        }
    }
}

@Composable
fun HomeBottomBar(
    modifier: Modifier = Modifier,
    onNewTodoClick: () -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(bottomBarHeight)
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.CenterEnd
    ) {
        FloatingActionButton(
            onClick = onNewTodoClick,
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            elevation = FloatingActionButtonDefaults.bottomAppBarFabElevation(),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = stringResource(R.string.add)
            )
        }
    }
}
private val bottomBarHeight = 80.dp



@Preview(showBackground = true)
@Composable
fun MyHomeBottomBarPreview(){
    HomeBottomBar(
        onNewTodoClick = {},
    )
}
@Preview(showBackground = true)
@Composable
fun MyViewBottomBarPreview(){
    ViewBottomBar(
        onEditClick = {},
        onDeleteClick = {}
    )
}
@Preview(showBackground = true)
@Composable
fun MyEditBottomBarPreview3(){
    EditBottomBar(
        onSaveClick = {},
    )
}
package simon.lab1.todoApp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import simon.lab1.todoApp.data.Edit
import simon.lab1.todoApp.data.Home
import simon.lab1.todoApp.data.View
import simon.lab1.todoApp.screen.EditScreen
import simon.lab1.todoApp.screen.HomeScreen
import simon.lab1.todoApp.screen.ViewScreen
import simon.lab1.todoApp.theme.Lab1TodoAppTheme

class TodoActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyTodoApp()
        }
    }
}

@Composable
fun MyTodoApp(){
    Lab1TodoAppTheme {
        val navController = rememberNavController()

        Surface {
            TodoNavHost(
                navController = navController,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}


@Composable
fun TodoNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    todoViewModel: TodoViewModel = viewModel()
){

    NavHost(
        navController = navController,
        startDestination = Home.route,
        modifier = modifier
    ){
        composable(route = Home.route) {
            HomeScreen(
                onViewClick = { todo ->
                    navController.navigateToView(todo.id)
                },
                onNewTodoClick = {
                    //val newTodo = todoViewModel.createEmptyTodo()
                    navController.navigate("edit/-1")
                },
                todoViewModel = todoViewModel
            )
        }

        composable(route = "${Edit.route}/{todoId}") { backStackEntry ->
            val todoId = backStackEntry.arguments?.getString("todoId")?.toIntOrNull()
            val todo = if (todoId == -1) {
                null
            } else {
                todoViewModel.getTodoById(todoId!!)
            }
            EditScreen(
                todo = todo,
                onSaveClick = { title, content ->
                    if (todo == null) {
                        if (title.isNotBlank()) {
                            todoViewModel.createTodo(title, content)
                        }
                    }
                     else {
                        todoViewModel.saveTodo(todo, title, content)
                    }
                    navController.navigate(Home.route) {
                        popUpTo(Home.route) { inclusive = false }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(route = "${View.route}/{todoId}") { backStackEntry ->
            val todoId = backStackEntry.arguments?.getString("todoId")?.toIntOrNull()
            val todo = todoId?.let { todoViewModel.getTodoById(it) }

            if(todo != null) {
                ViewScreen(
                    todo = todo,
                    todoViewModel = todoViewModel,
                    onConfirmClick = {
                        navController.navigate(Home.route) {
                            popUpTo(Home.route) { inclusive = false }
                            launchSingleTop = true
                        }
                    },
                    onEditClick = {navController.navigateToEdit(todoId)}
                )
            }
        }
    }
}


fun NavHostController.navigateToView(todoId: Int) {
    this.navigate("view/$todoId") {
        popUpTo(Home.route) { inclusive = false }
        launchSingleTop = true
    }
}

fun NavHostController.navigateToEdit(todoId: Int) {
    this.navigate("edit/$todoId") { launchSingleTop = true }
}

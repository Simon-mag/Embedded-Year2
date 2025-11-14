package simon.lab1.todoApp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import simon.lab1.todoApp.data.*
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
        //val currentBackStack by navController.currentBackStackEntryAsState()
        //val currentDestination = currentBackStack?.destination
        //val currentScreen =  todoScreens.find { it.route == currentDestination?.route } ?: Home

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
                    val newTodo = todoViewModel.createEmptyTodo()
                    navController.navigateToEdit(newTodo.id)
                },
                todoViewModel = todoViewModel
            )
        }

        composable(route = "${Edit.route}/{todoId}") { backStackEntry ->
            val todoId = backStackEntry.arguments?.getString("todoId")?.toIntOrNull()
            val todo = todoId?.let { todoViewModel.getTodoById(it) }

            if(todo != null) {
                EditScreen(
                    todo = todo,
                    onSaveClick = {title, content ->
                        todoViewModel.saveTodo(todo,title,content)
                        navController.navigateToView(todoId)
                    }
                )
            }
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

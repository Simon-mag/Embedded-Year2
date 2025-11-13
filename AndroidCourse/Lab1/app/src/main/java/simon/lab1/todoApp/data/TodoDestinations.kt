package simon.lab1.todoApp.data

interface TodoDestination {
    val route: String
}

object Home : TodoDestination {
    override val route = "home"
}

object Edit : TodoDestination {
    override val route = "edit"
    const val routeWithArgs = "edit/{todoId}"
    const val todoIdArg = "todoId"
}

object View : TodoDestination {
    override val route = "view"
    const val routeWithArgs = "view/{todoId}"
    const val todoIdArg = "todoId"
}

val todoScreens = listOf(Home, Edit, View)

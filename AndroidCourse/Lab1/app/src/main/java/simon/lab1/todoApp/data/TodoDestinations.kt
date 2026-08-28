package simon.lab1.todoApp.data

interface TodoDestination {
    val route: String
}

object Home : TodoDestination {
    override val route = "home"
}

object Edit : TodoDestination {
    override val route = "edit"
}

object View : TodoDestination {
    override val route = "view"
}
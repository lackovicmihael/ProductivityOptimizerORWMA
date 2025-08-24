package hr.ferit.mihaellackovic.productivityoptimizer.model

data class Task(
    var id: String = "",
    val text: String = "",
    val completed: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

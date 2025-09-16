package hr.ferit.mihaellackovic.productivityoptimizer.viewmodel

import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestore
import hr.ferit.mihaellackovic.productivityoptimizer.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TaskViewModel : ViewModel() {

    private val tasksCollection = FirebaseFirestore.getInstance().collection("tasks")

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    init {
        tasksCollection.addSnapshotListener { snapshot, _ ->
            _tasks.value = snapshot?.mapNotNull { doc ->
                doc.toObject(Task::class.java)?.copy(id = doc.id)
            } ?: emptyList()
        }
    }

    fun addTask(text: String) {
        if (text.isNotBlank()) {
            val newTask = Task("", text.trim(), false, System.currentTimeMillis())
            tasksCollection.add(newTask)
        }
    }

    fun toggleTaskDone(task: Task) {
        if (task.id.isNotBlank()) {
            tasksCollection.document(task.id).update("completed", !task.completed)
        }
    }

    fun deleteTask(task: Task) {
        if (task.id.isNotBlank()) {
            tasksCollection.document(task.id).delete()
        }
    }
}

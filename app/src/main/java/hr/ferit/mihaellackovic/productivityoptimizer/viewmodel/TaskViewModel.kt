package hr.ferit.mihaellackovic.productivityoptimizer.viewmodel

import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.toObject
import hr.ferit.mihaellackovic.productivityoptimizer.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TaskViewModel : ViewModel() {

    private val firestore = FirebaseFirestore.getInstance()
    private val tasksCollection = firestore.collection("tasks")

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    init {
        fetchTasks()
    }

    private fun fetchTasks() {
        tasksCollection
            .orderBy("timestamp", com.google.firebase.firestore.Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null || snapshot == null) return@addSnapshotListener
                val taskList = snapshot.documents.mapNotNull { doc ->
                    val task = doc.toObject<Task>()
                    task?.copy(id = doc.id)
                }
                _tasks.value = taskList
            }
    }

    fun addTask(text: String) {
        val newTask = Task(text = text, completed = false)
        tasksCollection.add(newTask)
    }

    fun updateTask(task: Task) {
        task.id.let { id ->
            tasksCollection.document(id).set(task)
        }
    }

    fun deleteTask(task: Task) {
        task.id.let { id ->
            tasksCollection.document(id).delete()
        }
    }

    fun toggleTaskDone(task: Task) {
        val updatedTask = task.copy(completed = !task.completed)
        updateTask(updatedTask)
    }
}

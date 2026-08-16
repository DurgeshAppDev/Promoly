package com.durgesh.promoly.activity

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.durgesh.promoly.R
import com.durgesh.promoly.adapter.AdapterTasks
import com.durgesh.promoly.model.ModelTasks
import com.durgesh.promoly.util.Constants
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class CompletedTasksActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore
    private lateinit var rvCompletedTasks: RecyclerView
    private lateinit var pbCompletedTasks: ProgressBar
    private lateinit var llEmptyTasks: View
    private lateinit var adapter: AdapterTasks
    private val completedTasksList = mutableListOf<ModelTasks>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_completed_tasks)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainCompletedTasks)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        findViewById<ImageButton>(R.id.btnBackCompletedTasks).setOnClickListener {
            onBackPressed()
        }

        rvCompletedTasks = findViewById(R.id.rvCompletedTasks)
        pbCompletedTasks = findViewById(R.id.pbCompletedTasks)
        llEmptyTasks = findViewById(R.id.llEmptyTasks)

        rvCompletedTasks.layoutManager = LinearLayoutManager(this)
        adapter = AdapterTasks(completedTasksList)
        rvCompletedTasks.adapter = adapter

        loadCompletedTasks()
    }

    private fun loadCompletedTasks() {
        val currentUserId = auth.currentUser?.uid ?: return
        pbCompletedTasks.visibility = View.VISIBLE
        llEmptyTasks.visibility = View.GONE

        // Load completed tasks
        db.collection(Constants.COLLECTION_TASKS)
            .whereEqualTo("userId", currentUserId)
            .get()
            .addOnSuccessListener { taskDocs ->
                completedTasksList.clear()
                for (doc in taskDocs) {
                    if (doc.getString("status") == "Completed") {
                        completedTasksList.add(ModelTasks(
                            id = doc.id,
                            taskImage = doc.getString("userProfileImage") ?: "",
                            taskTitle = doc.getString("projectTitle") ?: "Task",
                            taskDescription = doc.getString("description") ?: "",
                            taskStatus = "Completed",
                            type = "task",
                            userId = currentUserId
                        ))
                    }
                }

                // Load completed collabs
                db.collection(Constants.COLLECTION_COLLABS)
                    .whereEqualTo("status", "Completed")
                    .get()
                    .addOnSuccessListener { collabDocs ->
                        for (doc in collabDocs) {
                            val sId = doc.getString("senderId") ?: ""
                            val rId = doc.getString("receiverId") ?: ""
                            if (sId == currentUserId || rId == currentUserId) {
                                val partnerName = if (sId == currentUserId) doc.getString("receiverName") else doc.getString("senderName")
                                val partnerImage = if (sId == currentUserId) doc.getString("receiverImage") else doc.getString("senderImage")
                                
                                completedTasksList.add(ModelTasks(
                                    id = doc.id,
                                    taskImage = partnerImage ?: "",
                                    taskTitle = doc.getString("taskTitle") ?: "Collab",
                                    taskDescription = "Completed with $partnerName",
                                    taskStatus = "Completed",
                                    type = "collab",
                                    userId = if (sId == currentUserId) rId else sId
                                ))
                            }
                        }

                        pbCompletedTasks.visibility = View.GONE
                        adapter.notifyDataSetChanged()

                        if (completedTasksList.isEmpty()) {
                            llEmptyTasks.visibility = View.VISIBLE
                        } else {
                            llEmptyTasks.visibility = View.GONE
                        }
                    }
            }
            .addOnFailureListener {
                pbCompletedTasks.visibility = View.GONE
            }
    }
}

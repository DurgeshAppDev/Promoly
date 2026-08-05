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
import com.durgesh.promoly.adapter.AdapterCollabRequest
import com.durgesh.promoly.model.ModelCollabRequest
import com.durgesh.promoly.util.Constants
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class NotificationsActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore
    private lateinit var rvNotifications: RecyclerView
    private lateinit var pbNotifications: ProgressBar
    private lateinit var llEmptyNotifications: View
    private lateinit var adapter: AdapterCollabRequest
    private val notificationList = mutableListOf<ModelCollabRequest>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_notifications)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainNotifications)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        findViewById<ImageButton>(R.id.btnBackNotifications).setOnClickListener {
            onBackPressed()
        }

        rvNotifications = findViewById(R.id.rvNotifications)
        pbNotifications = findViewById(R.id.pbNotifications)
        llEmptyNotifications = findViewById(R.id.llEmptyNotifications)

        rvNotifications.layoutManager = LinearLayoutManager(this)
        adapter = AdapterCollabRequest(notificationList) {
            loadNotifications()
        }
        rvNotifications.adapter = adapter

        loadNotifications()
    }

    private fun loadNotifications() {
        val currentUserId = auth.currentUser?.uid ?: return
        pbNotifications.visibility = View.VISIBLE
        llEmptyNotifications.visibility = View.GONE

        db.collection(Constants.COLLECTION_COLLABS)
            .whereEqualTo("receiverId", currentUserId)
            .whereEqualTo("status", "Pending")
            .get()
            .addOnSuccessListener { documents ->
                pbNotifications.visibility = View.GONE
                notificationList.clear()
                for (doc in documents) {
                    val request = ModelCollabRequest(
                        id = doc.id,
                        coProfileImg = doc.getString("senderImage") ?: "",
                        coName = doc.getString("senderName") ?: "Name",
                        coDescription = "Collab on: ${doc.getString("taskTitle") ?: "Project"}",
                        senderId = doc.getString("senderId") ?: "",
                        taskId = doc.getString("taskId") ?: "",
                        status = doc.getString("status") ?: "Pending"
                    )
                    notificationList.add(request)
                }
                adapter.notifyDataSetChanged()

                if (notificationList.isEmpty()) {
                    llEmptyNotifications.visibility = View.VISIBLE
                } else {
                    llEmptyNotifications.visibility = View.GONE
                }
            }
            .addOnFailureListener {
                pbNotifications.visibility = View.GONE
            }
    }
}

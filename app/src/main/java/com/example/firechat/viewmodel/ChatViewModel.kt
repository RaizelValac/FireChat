package com.example.firechat.viewmodel

import com.example.firechat.data.Message
import kotlin.jvm.java



import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {

    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("messages")

    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages =  _messages.asStateFlow()


    init {
        listenForMessages()
    }


    private fun listenForMessages() {
        collection
            .orderBy("timestamp", Query.Direction.ASCENDING) // Oldest top, Newest bottom
            .addSnapshotListener { snapshot, error ->
                if (error != null || snapshot == null) {
                    return@addSnapshotListener
                }


                val msgList = snapshot.toObjects(Message::class.java)
                _messages.value = msgList
            }
    }


    fun sendMessage(text: String, userId: String, userEmail: String) {
        val newMessage = Message(
            text = text,
            senderId = userId,
            senderEmail = userEmail,
            timestamp = System.currentTimeMillis()
        )


        collection.add(newMessage)
    }
}
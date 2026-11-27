package com.wongani.familyplanning.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity representing a group chat message in the Family Planner application.
 */
@Entity(tableName = "chat_messages")
data class ChatMessage(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val senderId: Long,
    val senderName: String,
    val senderPhotoUri: String? = null,
    val message: String,
    val timestamp: String
)

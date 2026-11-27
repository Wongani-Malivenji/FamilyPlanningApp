package com.wongani.familyplanning.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity representing a family plan/goal.
 * Categories include: Housing, Education, Business, Property, Event, Savings, General.
 * Statuses: PENDING, IN_PROGRESS, COMPLETED.
 */
@Entity(tableName = "family_plans")
data class FamilyPlan(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val category: String = "General", // e.g., "Housing", "Education", "Business", "Event", "Savings"
    val targetDate: String = "", // Formatted as YYYY-MM-DD
    val status: String = STATUS_PENDING,
    val createdDate: String = ""
) {
    companion object {
        const val STATUS_PENDING = "PENDING"
        const val STATUS_IN_PROGRESS = "IN_PROGRESS"
        const val STATUS_COMPLETED = "COMPLETED"

        val CATEGORIES = listOf(
            "Housing",
            "Education",
            "Business",
            "Property",
            "Event",
            "Savings",
            "General"
        )
    }
}

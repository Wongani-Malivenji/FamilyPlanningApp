package com.wongani.familyplanning.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Entity representing a task belonging to a family plan.
 * Flow: PENDING -> IN_PROGRESS -> COMPLETED
 */
@Entity(
    tableName = "plan_tasks",
    foreignKeys = [
        ForeignKey(
            entity = FamilyPlan::class,
            parentColumns = ["id"],
            childColumns = ["planId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["planId"]), Index(value = ["assignedMemberId"])]
)
data class PlanTask(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val planId: Long,
    val title: String,
    @ColumnInfo(defaultValue = "")
    val description: String = "",
    @ColumnInfo(defaultValue = "0")
    val assignedMemberId: Long = 0,
    @ColumnInfo(defaultValue = "Unassigned")
    val assignedMemberName: String = "Unassigned",
    @ColumnInfo(defaultValue = "")
    val deadline: String = "", // Formatted as YYYY-MM-DD
    @ColumnInfo(defaultValue = STATUS_PENDING)
    val status: String = STATUS_PENDING,
    val progressPhotoUri: String? = null,
    @ColumnInfo(defaultValue = "")
    val progressNotes: String = "",
    @ColumnInfo(defaultValue = "")
    val targetItemsRaw: String = "", // "Target 1||Target 2"
    @ColumnInfo(defaultValue = "")
    val completedTargetsRaw: String = "", // "Target 1"
    @ColumnInfo(defaultValue = "")
    val customWorkDone: String = "", // Custom work done not listed in targets
    val lastReminderMessage: String? = null,
    val lastReminderTime: String? = null,
    @ColumnInfo(defaultValue = "0")
    val needsAdminReview: Boolean = false,
    val adminValuedPercentage: Int? = null
) {
    val targetList: List<String>
        get() = if (targetItemsRaw.isBlank()) emptyList() else targetItemsRaw.split("||").map { it.trim() }.filter { it.isNotEmpty() }

    val completedTargetList: List<String>
        get() = if (completedTargetsRaw.isBlank()) emptyList() else completedTargetsRaw.split("||").map { it.trim() }.filter { it.isNotEmpty() }

    val effectiveProgressPercent: Int
        get() {
            if (adminValuedPercentage != null) return adminValuedPercentage.coerceIn(0, 100)
            if (status == STATUS_COMPLETED) return 100
            val targets = targetList
            if (targets.isNotEmpty()) {
                val done = completedTargetList.count { it in targets }
                return ((done.toFloat() / targets.size) * 100).toInt()
            }
            return when (status) {
                STATUS_IN_PROGRESS -> 50
                else -> 0
            }
        }

    companion object {
        const val STATUS_PENDING = "PENDING"
        const val STATUS_IN_PROGRESS = "IN_PROGRESS"
        const val STATUS_COMPLETED = "COMPLETED"

        val ALL_STATUSES = listOf(STATUS_PENDING, STATUS_IN_PROGRESS, STATUS_COMPLETED)
    }
}

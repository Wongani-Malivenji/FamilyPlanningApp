package com.wongani.familyplanning.data.model

import androidx.room.Embedded
import androidx.room.Relation

/**
 * 1-to-Many relation model combining a FamilyPlan with its list of PlanTasks.
 * Provides helper properties for calculating progress percentage and dynamic status.
 */
data class PlanWithTasks(
    @Embedded
    val plan: FamilyPlan,

    @Relation(
        parentColumn = "id",
        entityColumn = "planId"
    )
    val tasks: List<PlanTask> = emptyList()
) {
    val totalTasks: Int get() = tasks.size
    val completedTasks: Int get() = tasks.count { it.status == PlanTask.STATUS_COMPLETED }
    val inProgressTasks: Int get() = tasks.count { it.status == PlanTask.STATUS_IN_PROGRESS }
    val pendingTasks: Int get() = tasks.count { it.status == PlanTask.STATUS_PENDING }

    /**
     * Progress percentage from 0.0 to 1.0 (for LinearProgressIndicator)
     */
    val progressPercent: Float
        get() = if (totalTasks == 0) {
            if (plan.status == FamilyPlan.STATUS_COMPLETED) 1f else 0f
        } else {
            completedTasks.toFloat() / totalTasks.toFloat()
        }

    val progressPercentInt: Int get() = (progressPercent * 100).toInt()

    /**
     * Dynamically derived status based on tasks completion
     */
    val effectiveStatus: String
        get() = when {
            plan.status == FamilyPlan.STATUS_COMPLETED -> FamilyPlan.STATUS_COMPLETED
            totalTasks == 0 -> plan.status
            completedTasks == totalTasks -> FamilyPlan.STATUS_COMPLETED
            completedTasks > 0 || inProgressTasks > 0 -> FamilyPlan.STATUS_IN_PROGRESS
            else -> FamilyPlan.STATUS_PENDING
        }
}

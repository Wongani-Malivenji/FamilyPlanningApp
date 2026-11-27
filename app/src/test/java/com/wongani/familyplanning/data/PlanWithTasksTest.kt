package com.wongani.familyplanning.data

import com.wongani.familyplanning.data.model.FamilyPlan
import com.wongani.familyplanning.data.model.PlanTask
import com.wongani.familyplanning.data.model.PlanWithTasks
import org.junit.Assert.assertEquals
import org.junit.Test

class PlanWithTasksTest {

    @Test
    fun testPlanProgressAndEffectiveStatus() {
        val plan = FamilyPlan(
            id = 1L,
            title = "Building House",
            status = FamilyPlan.STATUS_IN_PROGRESS,
            category = "Housing"
        )

        val task1 = PlanTask(
            id = 101L,
            planId = 1L,
            title = "Procure Cement",
            status = PlanTask.STATUS_COMPLETED
        )

        val task2 = PlanTask(
            id = 102L,
            planId = 1L,
            title = "Erect Walls",
            status = PlanTask.STATUS_PENDING
        )

        val planWithTasks = PlanWithTasks(
            plan = plan,
            tasks = listOf(task1, task2)
        )

        assertEquals(2, planWithTasks.totalTasks)
        assertEquals(1, planWithTasks.completedTasks)
        assertEquals(0.5f, planWithTasks.progressPercent, 0.01f)
        assertEquals(50, planWithTasks.progressPercentInt)
        assertEquals(FamilyPlan.STATUS_IN_PROGRESS, planWithTasks.effectiveStatus)
    }

    @Test
    fun testAllTasksCompletedStatus() {
        val plan = FamilyPlan(
            id = 2L,
            title = "Family Reunion",
            status = FamilyPlan.STATUS_IN_PROGRESS,
            category = "Event"
        )

        val task1 = PlanTask(id = 201L, planId = 2L, title = "Book Venue", status = PlanTask.STATUS_COMPLETED)
        val task2 = PlanTask(id = 202L, planId = 2L, title = "Catering", status = PlanTask.STATUS_COMPLETED)

        val planWithTasks = PlanWithTasks(plan = plan, tasks = listOf(task1, task2))

        assertEquals(1.0f, planWithTasks.progressPercent, 0.01f)
        assertEquals(100, planWithTasks.progressPercentInt)
        assertEquals(FamilyPlan.STATUS_COMPLETED, planWithTasks.effectiveStatus)
    }
}

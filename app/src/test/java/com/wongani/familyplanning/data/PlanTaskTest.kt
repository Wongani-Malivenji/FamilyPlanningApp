package com.wongani.familyplanning.data

import com.wongani.familyplanning.data.model.PlanTask
import org.junit.Assert.assertEquals
import org.junit.Test

class PlanTaskTest {

    @Test
    fun testTargetChecklistParsing() {
        val task = PlanTask(
            planId = 1L,
            title = "Procure cement and gravel",
            targetItemsRaw = "120 Cement bags||Gravel load||Transport arrangement",
            completedTargetsRaw = "120 Cement bags||Transport arrangement"
        )

        val targetList = task.targetList
        val completedList = task.completedTargetList

        assertEquals(3, targetList.size)
        assertEquals("120 Cement bags", targetList[0])
        assertEquals("Gravel load", targetList[1])
        assertEquals("Transport arrangement", targetList[2])

        assertEquals(2, completedList.size)
        assertEquals("120 Cement bags", completedList[0])
        assertEquals("Transport arrangement", completedList[1])
    }

    @Test
    fun testEffectiveProgressPercentFromTargets() {
        val task = PlanTask(
            planId = 1L,
            title = "Foundation Slab",
            status = PlanTask.STATUS_IN_PROGRESS,
            targetItemsRaw = "Dig foundation||Pour concrete||Slab cure||Inspect",
            completedTargetsRaw = "Dig foundation||Pour concrete"
        )

        // 2 out of 4 targets completed = 50%
        assertEquals(50, task.effectiveProgressPercent)
    }

    @Test
    fun testAdminValuedPercentageOverride() {
        val task = PlanTask(
            planId = 1L,
            title = "Foundation Slab",
            status = PlanTask.STATUS_IN_PROGRESS,
            targetItemsRaw = "Dig foundation||Pour concrete||Slab cure||Inspect",
            completedTargetsRaw = "Dig foundation", // 1/4 = 25% calculated
            adminValuedPercentage = 80 // Admin values work at 80%
        )

        assertEquals(80, task.effectiveProgressPercent)
    }
}

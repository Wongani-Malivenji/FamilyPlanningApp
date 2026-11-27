package com.wongani.familyplanning.data.repository

import com.wongani.familyplanning.data.local.FamilyDao
import com.wongani.familyplanning.data.local.DatabaseInitializer
import com.wongani.familyplanning.data.model.ChatMessage
import com.wongani.familyplanning.data.model.FamilyMember
import com.wongani.familyplanning.data.model.FamilyPlan
import com.wongani.familyplanning.data.model.PlanTask
import com.wongani.familyplanning.data.model.PlanWithTasks
import kotlinx.coroutines.flow.Flow

/**
 * Repository providing a clean API for the data layer.
 */
class FamilyRepository(private val dao: FamilyDao) {

    val allPlansWithTasks: Flow<List<PlanWithTasks>> = dao.getAllPlansWithTasks()

    val allMembers: Flow<List<FamilyMember>> = dao.getAllApprovedMembers()

    val pendingMembers: Flow<List<FamilyMember>> = dao.getPendingMembers()

    val allTasks: Flow<List<PlanTask>> = dao.getAllTasks()

    val allChatMessages: Flow<List<ChatMessage>> = dao.getAllChatMessages()

    fun getPlanWithTasks(planId: Long): Flow<PlanWithTasks?> {
        return dao.getPlanWithTasksById(planId)
    }

    fun getTasksForMember(memberId: Long): Flow<List<PlanTask>> {
        return dao.getTasksForMember(memberId)
    }

    suspend fun insertPlan(plan: FamilyPlan): Long {
        return dao.insertPlan(plan)
    }

    suspend fun updatePlan(plan: FamilyPlan) {
        dao.updatePlan(plan)
    }

    suspend fun deletePlan(plan: FamilyPlan) {
        dao.deletePlan(plan)
    }

    suspend fun insertTask(task: PlanTask): Long {
        return dao.insertTask(task)
    }

    suspend fun updateTask(task: PlanTask) {
        dao.updateTask(task)
    }

    suspend fun deleteTask(task: PlanTask) {
        dao.deleteTask(task)
    }

    suspend fun updateTaskStatus(taskId: Long, newStatus: String) {
        dao.updateTaskStatus(taskId, newStatus)
    }

    suspend fun updateTaskProgressWithPhoto(taskId: Long, newStatus: String, photoUri: String?, notes: String) {
        dao.updateTaskProgressWithPhoto(taskId, newStatus, photoUri, notes)
    }

    suspend fun sendTaskReminder(taskId: Long, message: String, timeStr: String) {
        dao.sendTaskReminder(taskId, message, timeStr)
    }

    suspend fun valueTaskPercentage(taskId: Long, percentage: Int) {
        dao.valueTaskPercentage(taskId, percentage)
    }

    suspend fun sendChatMessage(message: ChatMessage): Long {
        return dao.insertChatMessage(message)
    }

    suspend fun insertMember(member: FamilyMember): Long {
        return dao.insertMember(member)
    }

    suspend fun approveMember(memberId: Long) {
        dao.approveMember(memberId)
    }

    suspend fun updateMember(member: FamilyMember) {
        dao.updateMember(member)
    }

    suspend fun deleteMember(member: FamilyMember) {
        dao.deleteMember(member)
    }

    suspend fun checkAndSeedInitialData() {
        DatabaseInitializer.cleanupDuplicates(dao)
        DatabaseInitializer.populateInitialData(dao)
    }
}

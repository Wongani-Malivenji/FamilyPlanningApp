package com.wongani.familyplanning.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.wongani.familyplanning.data.model.ChatMessage
import com.wongani.familyplanning.data.model.FamilyMember
import com.wongani.familyplanning.data.model.FamilyPlan
import com.wongani.familyplanning.data.model.PlanTask
import com.wongani.familyplanning.data.model.PlanWithTasks
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Room database operations.
 */
@Dao
interface FamilyDao {

    // ==================== Family Plans ====================

    @Transaction
    @Query("SELECT * FROM family_plans ORDER BY id DESC")
    fun getAllPlansWithTasks(): Flow<List<PlanWithTasks>>

    @Transaction
    @Query("SELECT * FROM family_plans WHERE id = :planId")
    fun getPlanWithTasksById(planId: Long): Flow<PlanWithTasks?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlan(plan: FamilyPlan): Long

    @Update
    suspend fun updatePlan(plan: FamilyPlan)

    @Delete
    suspend fun deletePlan(plan: FamilyPlan)

    @Query("DELETE FROM family_plans WHERE id = :planId")
    suspend fun deletePlanById(planId: Long)

    // ==================== Tasks ====================

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: PlanTask): Long

    @Update
    suspend fun updateTask(task: PlanTask)

    @Delete
    suspend fun deleteTask(task: PlanTask)

    @Query("UPDATE plan_tasks SET status = :newStatus WHERE id = :taskId")
    suspend fun updateTaskStatus(taskId: Long, newStatus: String)

    @Query("UPDATE plan_tasks SET status = :newStatus, progressPhotoUri = :photoUri, progressNotes = :notes WHERE id = :taskId")
    suspend fun updateTaskProgressWithPhoto(taskId: Long, newStatus: String, photoUri: String?, notes: String)

    @Query("UPDATE plan_tasks SET lastReminderMessage = :message, lastReminderTime = :timeStr WHERE id = :taskId")
    suspend fun sendTaskReminder(taskId: Long, message: String, timeStr: String)

    @Query("UPDATE plan_tasks SET adminValuedPercentage = :percentage, needsAdminReview = 0 WHERE id = :taskId")
    suspend fun valueTaskPercentage(taskId: Long, percentage: Int)

    @Query("SELECT * FROM plan_tasks WHERE assignedMemberId = :memberId ORDER BY deadline ASC")
    fun getTasksForMember(memberId: Long): Flow<List<PlanTask>>

    @Query("SELECT * FROM plan_tasks ORDER BY deadline ASC")
    fun getAllTasks(): Flow<List<PlanTask>>

    // ==================== Group Chat ====================

    @Query("SELECT * FROM chat_messages ORDER BY id ASC")
    fun getAllChatMessages(): Flow<List<ChatMessage>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChatMessage(message: ChatMessage): Long

    // ==================== Family Members ====================

    @Query("SELECT * FROM family_members WHERE isApproved = 1 ORDER BY role ASC, name ASC")
    fun getAllApprovedMembers(): Flow<List<FamilyMember>>

    @Query("SELECT * FROM family_members WHERE isApproved = 0 ORDER BY id DESC")
    fun getPendingMembers(): Flow<List<FamilyMember>>

    @Query("SELECT * FROM family_members ORDER BY role ASC, name ASC")
    fun getAllMembers(): Flow<List<FamilyMember>>

    @Query("SELECT * FROM family_members WHERE id = :id")
    fun getMemberById(id: Long): Flow<FamilyMember?>

    @Query("UPDATE family_members SET isApproved = 1 WHERE id = :id")
    suspend fun approveMember(id: Long)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMember(member: FamilyMember): Long

    @Update
    suspend fun updateMember(member: FamilyMember)

    @Delete
    suspend fun deleteMember(member: FamilyMember)

    @Query("SELECT * FROM family_members ORDER BY id ASC")
    suspend fun getAllMembersSync(): List<FamilyMember>

    @Query("SELECT * FROM family_plans ORDER BY id ASC")
    suspend fun getAllPlansSync(): List<FamilyPlan>

    @Query("UPDATE plan_tasks SET assignedMemberId = :newMemberId WHERE assignedMemberId = :oldMemberId")
    suspend fun remapTaskMember(oldMemberId: Long, newMemberId: Long)

    @Query("SELECT COUNT(*) FROM family_members")
    suspend fun getMemberCount(): Int
}

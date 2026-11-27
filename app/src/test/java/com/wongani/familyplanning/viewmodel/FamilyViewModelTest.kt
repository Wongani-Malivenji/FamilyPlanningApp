package com.wongani.familyplanning.viewmodel

import com.wongani.familyplanning.data.local.FamilyDao
import com.wongani.familyplanning.data.model.ChatMessage
import com.wongani.familyplanning.data.model.FamilyMember
import com.wongani.familyplanning.data.model.FamilyPlan
import com.wongani.familyplanning.data.model.PlanTask
import com.wongani.familyplanning.data.model.PlanWithTasks
import com.wongani.familyplanning.data.repository.FamilyRepository
import com.wongani.familyplanning.ui.viewmodel.FamilyViewModel
import com.wongani.familyplanning.ui.viewmodel.LoginResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FamilyViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var fakeDao: FakeFamilyDao
    private lateinit var repository: FamilyRepository
    private lateinit var viewModel: FamilyViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        fakeDao = FakeFamilyDao()
        repository = FamilyRepository(fakeDao)
        viewModel = FamilyViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun testLoginApprovedAndUnapproved() {
        val approvedAdmin = FamilyMember(id = 1L, name = "Wongani", relation = "Father", role = "ADMIN", password = "1234", isApproved = true)
        val unapprovedMember = FamilyMember(id = 2L, name = "New User", relation = "Cousin", role = "MEMBER", password = "1234", isApproved = false)

        val resultSuccess = viewModel.login(approvedAdmin, "1234")
        assertEquals(LoginResult.Success, resultSuccess)

        val resultPending = viewModel.login(unapprovedMember, "1234")
        assertEquals(LoginResult.PendingApproval, resultPending)

        val resultInvalidPass = viewModel.login(approvedAdmin, "wrong_pass")
        assertEquals(LoginResult.InvalidPassword, resultInvalidPass)
    }

    @Test
    fun testFilterAndSearchQuery() {
        viewModel.setFilter("IN_PROGRESS")
        assertEquals("IN_PROGRESS", viewModel.selectedFilter.value)

        viewModel.setSearchQuery("House")
        assertEquals("House", viewModel.searchQuery.value)
    }

    @Test
    fun testCreatePlanAndAddTask() {
        viewModel.createPlan(
            title = "Solar Power Installation",
            description = "Install 5kVA solar inverter",
            category = "Housing",
            targetDate = "2026-11-30"
        )
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(1, fakeDao.insertedPlans.size)
        assertEquals("Solar Power Installation", fakeDao.insertedPlans.first().title)

        viewModel.addTask(
            planId = 1L,
            title = "Procure solar panels",
            description = "Source 10 mono panels",
            assignedMemberId = 2L,
            assignedMemberName = "Tione Malivenji",
            deadline = "2026-11-15",
            targetItemsRaw = "Panel 1||Panel 2"
        )
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(1, fakeDao.insertedTasks.size)
        assertEquals("Procure solar panels", fakeDao.insertedTasks.first().title)
    }

    @Test
    fun testMemberSignUpAndApproval() {
        var submittedApproved = true
        viewModel.signUp(
            name = "Kondwani Phiri",
            relation = "Uncle",
            role = "MEMBER",
            phone = "+265 999 888 777",
            password = "pass",
            photoUri = null,
            onSubmitted = { submittedApproved = it }
        )
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(false, submittedApproved)
        assertEquals(1, fakeDao.insertedMembers.size)
        assertEquals(false, fakeDao.insertedMembers.first().isApproved)

        val newMember = fakeDao.insertedMembers.first().copy(id = 5L)
        viewModel.approveMember(newMember)
        testDispatcher.scheduler.advanceUntilIdle()
        assertTrue(fakeDao.approvedMemberIds.contains(5L))
    }

    private class FakeFamilyDao : FamilyDao {
        val membersFlow = MutableStateFlow<List<FamilyMember>>(emptyList())
        val plansFlow = MutableStateFlow<List<PlanWithTasks>>(emptyList())
        val tasksFlow = MutableStateFlow<List<PlanTask>>(emptyList())
        val chatFlow = MutableStateFlow<List<ChatMessage>>(emptyList())

        val insertedPlans = mutableListOf<FamilyPlan>()
        val insertedTasks = mutableListOf<PlanTask>()
        val insertedMembers = mutableListOf<FamilyMember>()
        val approvedMemberIds = mutableListOf<Long>()

        override fun getAllApprovedMembers(): Flow<List<FamilyMember>> = membersFlow
        override fun getPendingMembers(): Flow<List<FamilyMember>> = membersFlow
        override fun getAllMembers(): Flow<List<FamilyMember>> = membersFlow
        override fun getMemberById(id: Long): Flow<FamilyMember?> = MutableStateFlow(null)
        override suspend fun approveMember(id: Long) {
            approvedMemberIds.add(id)
        }
        override suspend fun insertMember(member: FamilyMember): Long {
            insertedMembers.add(member)
            return member.id
        }
        override suspend fun updateMember(member: FamilyMember) {}
        override suspend fun deleteMember(member: FamilyMember) {}
        override suspend fun getAllMembersSync(): List<FamilyMember> = emptyList()
        override suspend fun getMemberCount(): Int = 0

        override fun getAllPlansWithTasks(): Flow<List<PlanWithTasks>> = plansFlow
        override fun getPlanWithTasksById(planId: Long): Flow<PlanWithTasks?> = MutableStateFlow(null)
        override suspend fun insertPlan(plan: FamilyPlan): Long {
            insertedPlans.add(plan)
            return plan.id
        }
        override suspend fun updatePlan(plan: FamilyPlan) {}
        override suspend fun deletePlan(plan: FamilyPlan) {}
        override suspend fun deletePlanById(planId: Long) {}
        override suspend fun getAllPlansSync(): List<FamilyPlan> = emptyList()

        override suspend fun insertTask(task: PlanTask): Long {
            insertedTasks.add(task)
            return task.id
        }
        override suspend fun updateTask(task: PlanTask) {}
        override suspend fun deleteTask(task: PlanTask) {}
        override suspend fun updateTaskStatus(taskId: Long, newStatus: String) {}
        override suspend fun updateTaskProgressWithPhoto(taskId: Long, newStatus: String, photoUri: String?, notes: String) {}
        override suspend fun sendTaskReminder(taskId: Long, message: String, timeStr: String) {}
        override suspend fun valueTaskPercentage(taskId: Long, percentage: Int) {}
        override fun getTasksForMember(memberId: Long): Flow<List<PlanTask>> = tasksFlow
        override fun getAllTasks(): Flow<List<PlanTask>> = tasksFlow
        override suspend fun remapTaskMember(oldMemberId: Long, newMemberId: Long) {}

        override fun getAllChatMessages(): Flow<List<ChatMessage>> = chatFlow
        override suspend fun insertChatMessage(message: ChatMessage): Long = message.id
    }
}

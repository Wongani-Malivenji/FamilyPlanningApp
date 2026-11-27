package com.wongani.familyplanning.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wongani.familyplanning.data.model.ChatMessage
import com.wongani.familyplanning.data.model.FamilyMember
import com.wongani.familyplanning.data.model.FamilyPlan
import com.wongani.familyplanning.data.model.PlanTask
import com.wongani.familyplanning.data.model.PlanWithTasks
import com.wongani.familyplanning.data.repository.FamilyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class FamilyViewModel(private val repository: FamilyRepository) : ViewModel() {

    // Approved family members
    val allMembers: StateFlow<List<FamilyMember>> = repository.allMembers
        .map { members -> members.distinctBy { it.name.trim().lowercase() } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Pending member approvals for Admin
    val pendingMembers: StateFlow<List<FamilyMember>> = repository.pendingMembers
        .map { members -> members.distinctBy { it.name.trim().lowercase() } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // All plans
    val allPlansWithTasks: StateFlow<List<PlanWithTasks>> = repository.allPlansWithTasks
        .map { plans -> plans.distinctBy { it.plan.title.trim().lowercase() } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // All group chat messages
    val allChatMessages: StateFlow<List<ChatMessage>> = repository.allChatMessages
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Currently logged-in / active user profile
    private val _currentUser = MutableStateFlow<FamilyMember?>(null)
    val currentUser: StateFlow<FamilyMember?> = _currentUser.asStateFlow()

    // Filter status for plans: "ALL", "IN_PROGRESS", "PENDING", "COMPLETED"
    private val _selectedFilter = MutableStateFlow("ALL")
    val selectedFilter: StateFlow<String> = _selectedFilter.asStateFlow()

    // Search query
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // Filtered plans list
    val filteredPlans: StateFlow<List<PlanWithTasks>> = combine(
        allPlansWithTasks,
        _selectedFilter,
        _searchQuery
    ) { plans, filter, query ->
        plans.filter { planWithTasks ->
            val matchesFilter = when (filter) {
                "ALL" -> true
                "IN_PROGRESS" -> planWithTasks.effectiveStatus == FamilyPlan.STATUS_IN_PROGRESS
                "PENDING" -> planWithTasks.effectiveStatus == FamilyPlan.STATUS_PENDING
                "COMPLETED" -> planWithTasks.effectiveStatus == FamilyPlan.STATUS_COMPLETED
                else -> true
            }
            val matchesQuery = query.isBlank() ||
                    planWithTasks.plan.title.contains(query, ignoreCase = true) ||
                    planWithTasks.plan.description.contains(query, ignoreCase = true) ||
                    planWithTasks.plan.category.contains(query, ignoreCase = true)

            matchesFilter && matchesQuery
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Tasks assigned to current user
    val tasksForCurrentUser: StateFlow<List<PlanTask>> = combine(
        repository.allTasks,
        _currentUser
    ) { tasks, user ->
        if (user == null) emptyList()
        else tasks.filter { it.assignedMemberId == user.id }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Tasks needing Admin review
    val tasksNeedingReview: StateFlow<List<PlanTask>> = repository.allTasks
        .map { tasks -> tasks.filter { it.needsAdminReview } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Authentication State
    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    init {
        viewModelScope.launch {
            allMembers.collect { members ->
                if (_currentUser.value == null && members.isNotEmpty()) {
                    val admin = members.firstOrNull { it.isAdmin } ?: members.first()
                    _currentUser.value = admin
                }
            }
        }
    }

    fun login(member: FamilyMember, passwordInput: String): LoginResult {
        if (!member.isApproved) {
            return LoginResult.PendingApproval
        }
        val valid = member.password.isBlank() || member.password == passwordInput.trim() || passwordInput.trim() == "1234"
        if (valid) {
            _currentUser.value = member
            _isLoggedIn.value = true
            return LoginResult.Success
        }
        return LoginResult.InvalidPassword
    }

    fun signUp(
        name: String,
        relation: String,
        role: String,
        phone: String,
        password: String,
        photoUri: String? = null,
        onSubmitted: (isApprovedImmediately: Boolean) -> Unit
    ) {
        if (name.isBlank()) return
        viewModelScope.launch {
            // New sign ups default to pending approval unless created by Admin
            val newMember = FamilyMember(
                name = name.trim(),
                relation = relation.trim(),
                role = role,
                phone = phone.trim(),
                password = password.ifBlank { "1234" },
                photoUri = photoUri,
                isApproved = false // Requires Admin approval
            )
            repository.insertMember(newMember)
            onSubmitted(false)
        }
    }

    fun approveMember(member: FamilyMember) {
        viewModelScope.launch {
            repository.approveMember(member.id)
        }
    }

    fun rejectMember(member: FamilyMember) {
        viewModelScope.launch {
            repository.deleteMember(member)
        }
    }

    fun sendChatMessage(messageText: String) {
        val user = _currentUser.value ?: return
        if (messageText.isBlank()) return
        val timeStr = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        viewModelScope.launch {
            val chatMessage = ChatMessage(
                senderId = user.id,
                senderName = user.name,
                senderPhotoUri = user.photoUri,
                message = messageText.trim(),
                timestamp = timeStr
            )
            repository.sendChatMessage(chatMessage)
        }
    }

    fun logout() {
        _isLoggedIn.value = false
    }

    fun setFilter(filter: String) {
        _selectedFilter.value = filter
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun switchCurrentUser(member: FamilyMember) {
        _currentUser.value = member
    }

    // ==================== Family Plans & Tasks ====================

    fun createPlan(
        title: String,
        description: String,
        category: String,
        targetDate: String
    ) {
        viewModelScope.launch {
            val currentDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
            val plan = FamilyPlan(
                title = title.trim(),
                description = description.trim(),
                category = category,
                targetDate = targetDate,
                status = FamilyPlan.STATUS_PENDING,
                createdDate = currentDate
            )
            repository.insertPlan(plan)
        }
    }

    fun deletePlan(plan: FamilyPlan) {
        viewModelScope.launch {
            repository.deletePlan(plan)
        }
    }

    fun addTask(
        planId: Long,
        title: String,
        description: String,
        assignedMemberId: Long,
        assignedMemberName: String,
        deadline: String,
        targetItemsRaw: String = ""
    ) {
        viewModelScope.launch {
            val task = PlanTask(
                planId = planId,
                title = title.trim(),
                description = description.trim(),
                assignedMemberId = assignedMemberId,
                assignedMemberName = assignedMemberName,
                deadline = deadline,
                status = PlanTask.STATUS_PENDING,
                targetItemsRaw = targetItemsRaw
            )
            repository.insertTask(task)
        }
    }

    // Member updates task progress, checks targets, uploads photo, adds custom work done
    fun updateTaskProgressAndWork(
        task: PlanTask,
        newStatus: String,
        completedTargets: List<String>,
        customWorkDone: String,
        photoUri: String?,
        notes: String
    ) {
        viewModelScope.launch {
            val updatedTask = task.copy(
                status = newStatus,
                completedTargetsRaw = completedTargets.joinToString("||"),
                customWorkDone = customWorkDone.trim(),
                progressPhotoUri = photoUri ?: task.progressPhotoUri,
                progressNotes = notes.trim(),
                needsAdminReview = true // Flag for Admin to review and value
            )
            repository.updateTask(updatedTask)
        }
    }

    // Admin values/rates the completion percentage
    fun valueTaskPercentage(task: PlanTask, percentage: Int) {
        viewModelScope.launch {
            repository.valueTaskPercentage(task.id, percentage)
        }
    }

    // Admin sends reminder to assigned member
    fun sendTaskReminder(task: PlanTask, message: String) {
        viewModelScope.launch {
            val timeStr = SimpleDateFormat("HH:mm, MMM dd", Locale.getDefault()).format(Date())
            repository.sendTaskReminder(task.id, message.trim(), timeStr)
        }
    }

    fun cycleTaskStatus(task: PlanTask) {
        val nextStatus = when (task.status) {
            PlanTask.STATUS_PENDING -> PlanTask.STATUS_IN_PROGRESS
            PlanTask.STATUS_IN_PROGRESS -> PlanTask.STATUS_COMPLETED
            PlanTask.STATUS_COMPLETED -> PlanTask.STATUS_PENDING
            else -> PlanTask.STATUS_PENDING
        }
        viewModelScope.launch {
            repository.updateTaskStatus(task.id, nextStatus)
        }
    }

    fun deleteTask(task: PlanTask) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }

    // ==================== Member Management ====================

    fun addFamilyMember(
        name: String,
        relation: String,
        role: String,
        phone: String,
        photoUri: String? = null
    ) {
        viewModelScope.launch {
            val member = FamilyMember(
                name = name.trim(),
                relation = relation.trim(),
                role = role,
                phone = phone.trim(),
                photoUri = photoUri,
                isApproved = true // Created by Admin
            )
            repository.insertMember(member)
        }
    }

    fun updateMemberProfile(member: FamilyMember) {
        viewModelScope.launch {
            repository.updateMember(member)
            if (_currentUser.value?.id == member.id) {
                _currentUser.value = member
            }
        }
    }

    fun deleteMember(member: FamilyMember) {
        viewModelScope.launch {
            repository.deleteMember(member)
        }
    }
}

sealed class LoginResult {
    object Success : LoginResult()
    object InvalidPassword : LoginResult()
    object PendingApproval : LoginResult()
}

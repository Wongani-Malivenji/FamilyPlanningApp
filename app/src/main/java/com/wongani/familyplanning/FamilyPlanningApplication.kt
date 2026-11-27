package com.wongani.familyplanning

import android.app.Application
import com.wongani.familyplanning.data.local.AppDatabase
import com.wongani.familyplanning.data.repository.FamilyRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class FamilyPlanningApplication : Application() {

    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    val database by lazy { AppDatabase.getDatabase(this, applicationScope) }
    val repository by lazy { FamilyRepository(database.familyDao()) }

    override fun onCreate() {
        super.onCreate()
        // Ensure sample data is populated on first launch
        applicationScope.launch {
            repository.checkAndSeedInitialData()
        }
    }
}

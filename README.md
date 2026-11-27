# Family Planning Application (Android Studio Project)

**Student Name:** Wongani Malivenji  
**Course:** COM 411 – Mobile Application Development  
**Version:** 1.0  
**Date:** September 2026  

---

## 📌 Project Overview
The **Family Planning Application** is a native Android application designed to help families:
* Create family plans and goals (e.g. Building a house, Paying school fees, Starting a business).
* Organize tasks and sub-activities under each plan.
* Assign responsibilities to specific family members.
* Set deadlines and target dates.
* Track progress dynamically (Pending → In Progress → Completed).
* Review records of completed plans in an archive.

---

## 🏗️ Architecture & Technology Stack
* **Language:** Kotlin
* **UI Framework:** Jetpack Compose (Material 3)
* **Architecture:** MVVM (Model - View - ViewModel)
* **Local Database:** Android Room (SQLite) with Flow & Coroutines
* **Navigation:** Jetpack Navigation Compose
* **State Management:** Kotlin StateFlow & Coroutines

---

## 📂 Mapping to Presentation Slides

| Slide | Requirement | Implementation in Code |
|---|---|---|
| **Slide 5** | Example Plans (Building house, school fees, business) | Pre-populated in `DatabaseInitializer.kt` and `FamilyPlan.kt` |
| **Slide 7** | Administrator & Member Roles | `FamilyMember.kt`, `AppTopBar.kt`, role checks in View & ViewModel |
| **Slide 8 & 9** | Use Case 1: Create Family Plan | `CreatePlanDialog.kt` & `FamilyViewModel.createPlan()` |
| **Slide 10** | Use Case 2: Add Task to Plan | `AddTaskDialog.kt` & `FamilyViewModel.addTask()` |
| **Slide 11** | Use Case 3: Update Task Progress (Pending → In Progress → Completed) | `MyTasksScreen.kt`, `PlanDetailScreen.kt`, `FamilyViewModel.cycleTaskStatus()` |
| **Slide 13** | Database Architecture | `AppDatabase.kt`, `FamilyDao.kt`, `FamilyMember.kt`, `FamilyPlan.kt`, `PlanTask.kt` |
| **Slide 4 & 15**| Completed Plans Archive | `CompletedPlansScreen.kt` |

---

## 🚀 How to Open and Run in Android Studio

1. Launch **Android Studio**.
2. Click **File** ➔ **Open...**
3. Navigate to and select this directory:
   ```
   C:\Users\bed_com_07_22\.gemini\antigravity\scratch\FamilyPlanningApp
   ```
4. Wait for Gradle sync to finish.
5. Click the green **Run (▶)** button to launch on an Android Emulator or physical device (Android 7.0 / API 24 or newer).

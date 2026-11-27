package com.wongani.familyplanning.data.local

import com.wongani.familyplanning.data.model.FamilyMember
import com.wongani.familyplanning.data.model.FamilyPlan
import com.wongani.familyplanning.data.model.PlanTask
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * Pre-populates the database with realistic sample family data
 * as demonstrated in the presentation slides (Building a house, school fees, business, etc.).
 */
object DatabaseInitializer {

    private val mutex = Mutex()

    /**
     * Cleans up any duplicate members or duplicate plans in the database.
     */
    suspend fun cleanupDuplicates(dao: FamilyDao) {
        mutex.withLock {
            // 1. Deduplicate members by name
            val allMembers = dao.getAllMembersSync()
            val membersByName = allMembers.groupBy { it.name.trim().lowercase() }
            for ((_, members) in membersByName) {
                if (members.size > 1) {
                    val primaryMember = members.first()
                    for (i in 1 until members.size) {
                        val duplicate = members[i]
                        // Remap any tasks assigned to duplicate member to the primary member
                        dao.remapTaskMember(duplicate.id, primaryMember.id)
                        dao.deleteMember(duplicate)
                    }
                }
            }

            // 2. Deduplicate plans by title
            val allPlans = dao.getAllPlansSync()
            val plansByTitle = allPlans.groupBy { it.title.trim().lowercase() }
            for ((_, plans) in plansByTitle) {
                if (plans.size > 1) {
                    for (i in 1 until plans.size) {
                        dao.deletePlan(plans[i])
                    }
                }
            }
        }
    }

    suspend fun populateInitialData(dao: FamilyDao) {
        mutex.withLock {
            if (dao.getMemberCount() > 0) {
                return@withLock
            }

        // 1. Add Family Members
        val adminId = dao.insertMember(
            FamilyMember(
                name = "Wongani Malivenji",
                relation = "Father",
                role = FamilyMember.ROLE_ADMIN,
                phone = "+265 991 234 567",
                password = "1234"
            )
        )

        val motherId = dao.insertMember(
            FamilyMember(
                name = "Chifundo Malivenji",
                relation = "Mother",
                role = FamilyMember.ROLE_MEMBER,
                phone = "+265 888 123 456",
                password = "1234"
            )
        )

        val sonId = dao.insertMember(
            FamilyMember(
                name = "Tione Malivenji",
                relation = "Son",
                role = FamilyMember.ROLE_MEMBER,
                phone = "+265 999 555 111",
                password = "1234"
            )
        )

        val daughterId = dao.insertMember(
            FamilyMember(
                name = "Limbani Malivenji",
                relation = "Daughter",
                role = FamilyMember.ROLE_MEMBER,
                phone = "+265 882 777 888",
                password = "1234"
            )
        )

        // 2. Plan 1: Building a Family House (Slide 5)
        val housePlanId = dao.insertPlan(
            FamilyPlan(
                title = "Building a Family House",
                description = "Constructing a 4-bedroom family home in Area 43. Target completion by end of year.",
                category = "Housing",
                targetDate = "2026-12-31",
                status = FamilyPlan.STATUS_IN_PROGRESS,
                createdDate = "2026-01-15"
            )
        )

        dao.insertTask(
            PlanTask(
                planId = housePlanId,
                title = "Procure 120 bags of cement and gravel",
                description = "Source materials from reliable supplier and arrange transport.",
                assignedMemberId = adminId,
                assignedMemberName = "Wongani Malivenji",
                deadline = "2026-03-30",
                status = PlanTask.STATUS_COMPLETED
            )
        )

        dao.insertTask(
            PlanTask(
                planId = housePlanId,
                title = "Hire certified civil contractor",
                description = "Compare quotations and sign construction contract.",
                assignedMemberId = motherId,
                assignedMemberName = "Chifundo Malivenji",
                deadline = "2026-04-15",
                status = PlanTask.STATUS_COMPLETED
            )
        )

        dao.insertTask(
            PlanTask(
                planId = housePlanId,
                title = "Complete foundation concrete and ground slab",
                description = "Supervise pouring of foundation slab.",
                assignedMemberId = adminId,
                assignedMemberName = "Wongani Malivenji",
                deadline = "2026-07-20",
                status = PlanTask.STATUS_IN_PROGRESS
            )
        )

        dao.insertTask(
            PlanTask(
                planId = housePlanId,
                title = "Erect walls and roof trussing",
                description = "Brickwork and roof iron sheets installation.",
                assignedMemberId = sonId,
                assignedMemberName = "Tione Malivenji",
                deadline = "2026-11-15",
                status = PlanTask.STATUS_PENDING
            )
        )

        // 3. Plan 2: Paying University & School Fees (Slide 5)
        val feesPlanId = dao.insertPlan(
            FamilyPlan(
                title = "Paying School & University Fees",
                description = "Organize and secure semester tuition fees for Tione and Limbani.",
                category = "Education",
                targetDate = "2026-09-15",
                status = FamilyPlan.STATUS_IN_PROGRESS,
                createdDate = "2026-05-10"
            )
        )

        dao.insertTask(
            PlanTask(
                planId = feesPlanId,
                title = "Collect university semester fee invoices",
                description = "Download fee structure from university student portal.",
                assignedMemberId = sonId,
                assignedMemberName = "Tione Malivenji",
                deadline = "2026-06-01",
                status = PlanTask.STATUS_COMPLETED
            )
        )

        dao.insertTask(
            PlanTask(
                planId = feesPlanId,
                title = "Allocate family monthly savings contribution",
                description = "Set aside planned amount from family business earnings.",
                assignedMemberId = motherId,
                assignedMemberName = "Chifundo Malivenji",
                deadline = "2026-07-30",
                status = PlanTask.STATUS_IN_PROGRESS
            )
        )

        dao.insertTask(
            PlanTask(
                planId = feesPlanId,
                title = "Complete bank transfer for tuition balance",
                description = "Pay tuition and keep stamped bank deposit slip.",
                assignedMemberId = adminId,
                assignedMemberName = "Wongani Malivenji",
                deadline = "2026-09-10",
                status = PlanTask.STATUS_PENDING
            )
        )

        // 4. Plan 3: Starting a Family Poultry Business (Slide 5)
        val businessPlanId = dao.insertPlan(
            FamilyPlan(
                title = "Starting Family Poultry Business",
                description = "Commercial egg production starting with 300 layers to generate secondary income.",
                category = "Business",
                targetDate = "2026-11-30",
                status = FamilyPlan.STATUS_PENDING,
                createdDate = "2026-06-01"
            )
        )

        dao.insertTask(
            PlanTask(
                planId = businessPlanId,
                title = "Build poultry shed with drinker system",
                description = "Erect well-ventilated structure in backyard garden.",
                assignedMemberId = sonId,
                assignedMemberName = "Tione Malivenji",
                deadline = "2026-10-15",
                status = PlanTask.STATUS_PENDING
            )
        )

        dao.insertTask(
            PlanTask(
                planId = businessPlanId,
                title = "Procure day-old chicks and starter feed",
                description = "Place order with poultry hatchery.",
                assignedMemberId = daughterId,
                assignedMemberName = "Limbani Malivenji",
                deadline = "2026-11-01",
                status = PlanTask.STATUS_PENDING
            )
        )

        // 5. Plan 4: December Family Reunion Event (Slide 5 - Completed Plan)
        val eventPlanId = dao.insertPlan(
            FamilyPlan(
                title = "Organizing Annual Family Reunion",
                description = "Mid-year family gathering and dinner celebration with extended relatives.",
                category = "Event",
                targetDate = "2026-08-20",
                status = FamilyPlan.STATUS_COMPLETED,
                createdDate = "2026-04-01"
            )
        )

        dao.insertTask(
            PlanTask(
                planId = eventPlanId,
                title = "Book garden pavilion venue",
                description = "Reserve venue and pay reservation deposit.",
                assignedMemberId = motherId,
                assignedMemberName = "Chifundo Malivenji",
                deadline = "2026-06-25",
                status = PlanTask.STATUS_COMPLETED
            )
        )

        dao.insertTask(
            PlanTask(
                planId = eventPlanId,
                title = "Coordinate catering and invitations",
                description = "Send WhatsApp invitations to all relatives and finalize food menu.",
                assignedMemberId = daughterId,
                assignedMemberName = "Limbani Malivenji",
                deadline = "2026-08-10",
                status = PlanTask.STATUS_COMPLETED
            )
        )
        }
    }
}

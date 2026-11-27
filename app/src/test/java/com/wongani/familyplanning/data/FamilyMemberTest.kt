package com.wongani.familyplanning.data

import com.wongani.familyplanning.data.model.FamilyMember
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FamilyMemberTest {

    @Test
    fun testAdminRoleCheck() {
        val admin = FamilyMember(
            name = "Wongani Malivenji",
            relation = "Father",
            role = FamilyMember.ROLE_ADMIN
        )

        val member = FamilyMember(
            name = "Tione Malivenji",
            relation = "Son",
            role = FamilyMember.ROLE_MEMBER
        )

        assertTrue(admin.isAdmin)
        assertFalse(member.isAdmin)
    }

    @Test
    fun testDefaultValues() {
        val newMember = FamilyMember(
            name = "Chifundo Malivenji",
            relation = "Mother"
        )

        assertEquals("MEMBER", newMember.role)
        assertEquals("1234", newMember.password)
        assertTrue(newMember.isApproved)
    }
}

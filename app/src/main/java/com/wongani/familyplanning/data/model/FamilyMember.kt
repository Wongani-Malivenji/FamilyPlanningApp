package com.wongani.familyplanning.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity representing a family member in the Family Planning Application.
 * Roles: "ADMIN" (Family Administrator) or "MEMBER" (Family Member).
 */
@Entity(tableName = "family_members")
data class FamilyMember(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val relation: String, // e.g., Father, Mother, Son, Daughter, Grandparent
    @ColumnInfo(defaultValue = ROLE_MEMBER)
    val role: String = ROLE_MEMBER, // "ADMIN" or "MEMBER"
    @ColumnInfo(defaultValue = "")
    val phone: String = "",
    @ColumnInfo(defaultValue = "1234")
    val password: String = "1234",
    val photoUri: String? = null,
    @ColumnInfo(defaultValue = "1")
    val isApproved: Boolean = true
) {
    val isAdmin: Boolean get() = role.equals(ROLE_ADMIN, ignoreCase = true)

    companion object {
        const val ROLE_ADMIN = "ADMIN"
        const val ROLE_MEMBER = "MEMBER"
    }
}

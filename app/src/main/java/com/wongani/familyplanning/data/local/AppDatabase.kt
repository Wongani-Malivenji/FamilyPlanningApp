package com.wongani.familyplanning.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.wongani.familyplanning.data.model.ChatMessage
import com.wongani.familyplanning.data.model.FamilyMember
import com.wongani.familyplanning.data.model.FamilyPlan
import com.wongani.familyplanning.data.model.PlanTask
import kotlinx.coroutines.CoroutineScope

/**
 * Main Room Database for the Family Planning Application.
 */
@Database(
    entities = [FamilyMember::class, FamilyPlan::class, PlanTask::class, ChatMessage::class],
    version = 5,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun familyDao(): FamilyDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE family_members ADD COLUMN password TEXT NOT NULL DEFAULT '1234'")
            }
        }

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE family_members ADD COLUMN photoUri TEXT")
                db.execSQL("ALTER TABLE plan_tasks ADD COLUMN progressPhotoUri TEXT")
                db.execSQL("ALTER TABLE plan_tasks ADD COLUMN progressNotes TEXT NOT NULL DEFAULT ''")
            }
        }

        private val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE family_members ADD COLUMN isApproved INTEGER NOT NULL DEFAULT 1")
                db.execSQL("ALTER TABLE plan_tasks ADD COLUMN targetItemsRaw TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE plan_tasks ADD COLUMN completedTargetsRaw TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE plan_tasks ADD COLUMN customWorkDone TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE plan_tasks ADD COLUMN lastReminderMessage TEXT")
                db.execSQL("ALTER TABLE plan_tasks ADD COLUMN lastReminderTime TEXT")
                db.execSQL("ALTER TABLE plan_tasks ADD COLUMN needsAdminReview INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE plan_tasks ADD COLUMN adminValuedPercentage INTEGER")
            }
        }

        private val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("DROP TABLE IF EXISTS `chat_messages`")
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `chat_messages` (" +
                            "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                            "`senderId` INTEGER NOT NULL, " +
                            "`senderName` TEXT NOT NULL, " +
                            "`senderPhotoUri` TEXT, " +
                            "`message` TEXT NOT NULL, " +
                            "`timestamp` TEXT NOT NULL)"
                )
            }
        }

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "family_planning_db"
                )
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5)
                    .fallbackToDestructiveMigration()
                    .addCallback(AppDatabaseCallback(scope))
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class AppDatabaseCallback(
            private val scope: CoroutineScope
        ) : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                // Seeding is safely orchestrated in FamilyPlanningApplication
            }
        }
    }
}

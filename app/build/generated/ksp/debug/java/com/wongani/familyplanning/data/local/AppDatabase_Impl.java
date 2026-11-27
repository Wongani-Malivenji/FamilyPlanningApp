package com.wongani.familyplanning.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile FamilyDao _familyDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(5) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `family_members` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `relation` TEXT NOT NULL, `role` TEXT NOT NULL DEFAULT 'MEMBER', `phone` TEXT NOT NULL DEFAULT '', `password` TEXT NOT NULL DEFAULT '1234', `photoUri` TEXT, `isApproved` INTEGER NOT NULL DEFAULT 1)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `family_plans` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `description` TEXT NOT NULL, `category` TEXT NOT NULL, `targetDate` TEXT NOT NULL, `status` TEXT NOT NULL, `createdDate` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `plan_tasks` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `planId` INTEGER NOT NULL, `title` TEXT NOT NULL, `description` TEXT NOT NULL DEFAULT '', `assignedMemberId` INTEGER NOT NULL DEFAULT 0, `assignedMemberName` TEXT NOT NULL DEFAULT 'Unassigned', `deadline` TEXT NOT NULL DEFAULT '', `status` TEXT NOT NULL DEFAULT 'PENDING', `progressPhotoUri` TEXT, `progressNotes` TEXT NOT NULL DEFAULT '', `targetItemsRaw` TEXT NOT NULL DEFAULT '', `completedTargetsRaw` TEXT NOT NULL DEFAULT '', `customWorkDone` TEXT NOT NULL DEFAULT '', `lastReminderMessage` TEXT, `lastReminderTime` TEXT, `needsAdminReview` INTEGER NOT NULL DEFAULT 0, `adminValuedPercentage` INTEGER, FOREIGN KEY(`planId`) REFERENCES `family_plans`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_plan_tasks_planId` ON `plan_tasks` (`planId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_plan_tasks_assignedMemberId` ON `plan_tasks` (`assignedMemberId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `chat_messages` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `senderId` INTEGER NOT NULL, `senderName` TEXT NOT NULL, `senderPhotoUri` TEXT, `message` TEXT NOT NULL, `timestamp` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '273f1a3acc621a58fdc69a085a940b8b')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `family_members`");
        db.execSQL("DROP TABLE IF EXISTS `family_plans`");
        db.execSQL("DROP TABLE IF EXISTS `plan_tasks`");
        db.execSQL("DROP TABLE IF EXISTS `chat_messages`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsFamilyMembers = new HashMap<String, TableInfo.Column>(8);
        _columnsFamilyMembers.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFamilyMembers.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFamilyMembers.put("relation", new TableInfo.Column("relation", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFamilyMembers.put("role", new TableInfo.Column("role", "TEXT", true, 0, "'MEMBER'", TableInfo.CREATED_FROM_ENTITY));
        _columnsFamilyMembers.put("phone", new TableInfo.Column("phone", "TEXT", true, 0, "''", TableInfo.CREATED_FROM_ENTITY));
        _columnsFamilyMembers.put("password", new TableInfo.Column("password", "TEXT", true, 0, "'1234'", TableInfo.CREATED_FROM_ENTITY));
        _columnsFamilyMembers.put("photoUri", new TableInfo.Column("photoUri", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFamilyMembers.put("isApproved", new TableInfo.Column("isApproved", "INTEGER", true, 0, "1", TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysFamilyMembers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesFamilyMembers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoFamilyMembers = new TableInfo("family_members", _columnsFamilyMembers, _foreignKeysFamilyMembers, _indicesFamilyMembers);
        final TableInfo _existingFamilyMembers = TableInfo.read(db, "family_members");
        if (!_infoFamilyMembers.equals(_existingFamilyMembers)) {
          return new RoomOpenHelper.ValidationResult(false, "family_members(com.wongani.familyplanning.data.model.FamilyMember).\n"
                  + " Expected:\n" + _infoFamilyMembers + "\n"
                  + " Found:\n" + _existingFamilyMembers);
        }
        final HashMap<String, TableInfo.Column> _columnsFamilyPlans = new HashMap<String, TableInfo.Column>(7);
        _columnsFamilyPlans.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFamilyPlans.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFamilyPlans.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFamilyPlans.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFamilyPlans.put("targetDate", new TableInfo.Column("targetDate", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFamilyPlans.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFamilyPlans.put("createdDate", new TableInfo.Column("createdDate", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysFamilyPlans = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesFamilyPlans = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoFamilyPlans = new TableInfo("family_plans", _columnsFamilyPlans, _foreignKeysFamilyPlans, _indicesFamilyPlans);
        final TableInfo _existingFamilyPlans = TableInfo.read(db, "family_plans");
        if (!_infoFamilyPlans.equals(_existingFamilyPlans)) {
          return new RoomOpenHelper.ValidationResult(false, "family_plans(com.wongani.familyplanning.data.model.FamilyPlan).\n"
                  + " Expected:\n" + _infoFamilyPlans + "\n"
                  + " Found:\n" + _existingFamilyPlans);
        }
        final HashMap<String, TableInfo.Column> _columnsPlanTasks = new HashMap<String, TableInfo.Column>(17);
        _columnsPlanTasks.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("planId", new TableInfo.Column("planId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("description", new TableInfo.Column("description", "TEXT", true, 0, "''", TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("assignedMemberId", new TableInfo.Column("assignedMemberId", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("assignedMemberName", new TableInfo.Column("assignedMemberName", "TEXT", true, 0, "'Unassigned'", TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("deadline", new TableInfo.Column("deadline", "TEXT", true, 0, "''", TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("status", new TableInfo.Column("status", "TEXT", true, 0, "'PENDING'", TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("progressPhotoUri", new TableInfo.Column("progressPhotoUri", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("progressNotes", new TableInfo.Column("progressNotes", "TEXT", true, 0, "''", TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("targetItemsRaw", new TableInfo.Column("targetItemsRaw", "TEXT", true, 0, "''", TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("completedTargetsRaw", new TableInfo.Column("completedTargetsRaw", "TEXT", true, 0, "''", TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("customWorkDone", new TableInfo.Column("customWorkDone", "TEXT", true, 0, "''", TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("lastReminderMessage", new TableInfo.Column("lastReminderMessage", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("lastReminderTime", new TableInfo.Column("lastReminderTime", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("needsAdminReview", new TableInfo.Column("needsAdminReview", "INTEGER", true, 0, "0", TableInfo.CREATED_FROM_ENTITY));
        _columnsPlanTasks.put("adminValuedPercentage", new TableInfo.Column("adminValuedPercentage", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPlanTasks = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysPlanTasks.add(new TableInfo.ForeignKey("family_plans", "CASCADE", "NO ACTION", Arrays.asList("planId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesPlanTasks = new HashSet<TableInfo.Index>(2);
        _indicesPlanTasks.add(new TableInfo.Index("index_plan_tasks_planId", false, Arrays.asList("planId"), Arrays.asList("ASC")));
        _indicesPlanTasks.add(new TableInfo.Index("index_plan_tasks_assignedMemberId", false, Arrays.asList("assignedMemberId"), Arrays.asList("ASC")));
        final TableInfo _infoPlanTasks = new TableInfo("plan_tasks", _columnsPlanTasks, _foreignKeysPlanTasks, _indicesPlanTasks);
        final TableInfo _existingPlanTasks = TableInfo.read(db, "plan_tasks");
        if (!_infoPlanTasks.equals(_existingPlanTasks)) {
          return new RoomOpenHelper.ValidationResult(false, "plan_tasks(com.wongani.familyplanning.data.model.PlanTask).\n"
                  + " Expected:\n" + _infoPlanTasks + "\n"
                  + " Found:\n" + _existingPlanTasks);
        }
        final HashMap<String, TableInfo.Column> _columnsChatMessages = new HashMap<String, TableInfo.Column>(6);
        _columnsChatMessages.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChatMessages.put("senderId", new TableInfo.Column("senderId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChatMessages.put("senderName", new TableInfo.Column("senderName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChatMessages.put("senderPhotoUri", new TableInfo.Column("senderPhotoUri", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChatMessages.put("message", new TableInfo.Column("message", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChatMessages.put("timestamp", new TableInfo.Column("timestamp", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysChatMessages = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesChatMessages = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoChatMessages = new TableInfo("chat_messages", _columnsChatMessages, _foreignKeysChatMessages, _indicesChatMessages);
        final TableInfo _existingChatMessages = TableInfo.read(db, "chat_messages");
        if (!_infoChatMessages.equals(_existingChatMessages)) {
          return new RoomOpenHelper.ValidationResult(false, "chat_messages(com.wongani.familyplanning.data.model.ChatMessage).\n"
                  + " Expected:\n" + _infoChatMessages + "\n"
                  + " Found:\n" + _existingChatMessages);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "273f1a3acc621a58fdc69a085a940b8b", "76f974519ed40dd982fb48fd57f12cac");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "family_members","family_plans","plan_tasks","chat_messages");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `family_members`");
      _db.execSQL("DELETE FROM `family_plans`");
      _db.execSQL("DELETE FROM `plan_tasks`");
      _db.execSQL("DELETE FROM `chat_messages`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(FamilyDao.class, FamilyDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public FamilyDao familyDao() {
    if (_familyDao != null) {
      return _familyDao;
    } else {
      synchronized(this) {
        if(_familyDao == null) {
          _familyDao = new FamilyDao_Impl(this);
        }
        return _familyDao;
      }
    }
  }
}

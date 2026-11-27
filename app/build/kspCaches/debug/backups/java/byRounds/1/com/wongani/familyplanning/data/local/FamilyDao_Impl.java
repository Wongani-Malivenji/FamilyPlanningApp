package com.wongani.familyplanning.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.wongani.familyplanning.data.model.ChatMessage;
import com.wongani.familyplanning.data.model.FamilyMember;
import com.wongani.familyplanning.data.model.FamilyPlan;
import com.wongani.familyplanning.data.model.PlanTask;
import com.wongani.familyplanning.data.model.PlanWithTasks;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class FamilyDao_Impl implements FamilyDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<FamilyPlan> __insertionAdapterOfFamilyPlan;

  private final EntityInsertionAdapter<PlanTask> __insertionAdapterOfPlanTask;

  private final EntityInsertionAdapter<ChatMessage> __insertionAdapterOfChatMessage;

  private final EntityInsertionAdapter<FamilyMember> __insertionAdapterOfFamilyMember;

  private final EntityDeletionOrUpdateAdapter<FamilyPlan> __deletionAdapterOfFamilyPlan;

  private final EntityDeletionOrUpdateAdapter<PlanTask> __deletionAdapterOfPlanTask;

  private final EntityDeletionOrUpdateAdapter<FamilyMember> __deletionAdapterOfFamilyMember;

  private final EntityDeletionOrUpdateAdapter<FamilyPlan> __updateAdapterOfFamilyPlan;

  private final EntityDeletionOrUpdateAdapter<PlanTask> __updateAdapterOfPlanTask;

  private final EntityDeletionOrUpdateAdapter<FamilyMember> __updateAdapterOfFamilyMember;

  private final SharedSQLiteStatement __preparedStmtOfDeletePlanById;

  private final SharedSQLiteStatement __preparedStmtOfUpdateTaskStatus;

  private final SharedSQLiteStatement __preparedStmtOfUpdateTaskProgressWithPhoto;

  private final SharedSQLiteStatement __preparedStmtOfSendTaskReminder;

  private final SharedSQLiteStatement __preparedStmtOfValueTaskPercentage;

  private final SharedSQLiteStatement __preparedStmtOfApproveMember;

  private final SharedSQLiteStatement __preparedStmtOfRemapTaskMember;

  public FamilyDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfFamilyPlan = new EntityInsertionAdapter<FamilyPlan>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `family_plans` (`id`,`title`,`description`,`category`,`targetDate`,`status`,`createdDate`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FamilyPlan entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getDescription());
        statement.bindString(4, entity.getCategory());
        statement.bindString(5, entity.getTargetDate());
        statement.bindString(6, entity.getStatus());
        statement.bindString(7, entity.getCreatedDate());
      }
    };
    this.__insertionAdapterOfPlanTask = new EntityInsertionAdapter<PlanTask>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `plan_tasks` (`id`,`planId`,`title`,`description`,`assignedMemberId`,`assignedMemberName`,`deadline`,`status`,`progressPhotoUri`,`progressNotes`,`targetItemsRaw`,`completedTargetsRaw`,`customWorkDone`,`lastReminderMessage`,`lastReminderTime`,`needsAdminReview`,`adminValuedPercentage`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PlanTask entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPlanId());
        statement.bindString(3, entity.getTitle());
        statement.bindString(4, entity.getDescription());
        statement.bindLong(5, entity.getAssignedMemberId());
        statement.bindString(6, entity.getAssignedMemberName());
        statement.bindString(7, entity.getDeadline());
        statement.bindString(8, entity.getStatus());
        if (entity.getProgressPhotoUri() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getProgressPhotoUri());
        }
        statement.bindString(10, entity.getProgressNotes());
        statement.bindString(11, entity.getTargetItemsRaw());
        statement.bindString(12, entity.getCompletedTargetsRaw());
        statement.bindString(13, entity.getCustomWorkDone());
        if (entity.getLastReminderMessage() == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.getLastReminderMessage());
        }
        if (entity.getLastReminderTime() == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, entity.getLastReminderTime());
        }
        final int _tmp = entity.getNeedsAdminReview() ? 1 : 0;
        statement.bindLong(16, _tmp);
        if (entity.getAdminValuedPercentage() == null) {
          statement.bindNull(17);
        } else {
          statement.bindLong(17, entity.getAdminValuedPercentage());
        }
      }
    };
    this.__insertionAdapterOfChatMessage = new EntityInsertionAdapter<ChatMessage>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `chat_messages` (`id`,`senderId`,`senderName`,`senderPhotoUri`,`message`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ChatMessage entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getSenderId());
        statement.bindString(3, entity.getSenderName());
        if (entity.getSenderPhotoUri() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getSenderPhotoUri());
        }
        statement.bindString(5, entity.getMessage());
        statement.bindString(6, entity.getTimestamp());
      }
    };
    this.__insertionAdapterOfFamilyMember = new EntityInsertionAdapter<FamilyMember>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `family_members` (`id`,`name`,`relation`,`role`,`phone`,`password`,`photoUri`,`isApproved`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FamilyMember entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getRelation());
        statement.bindString(4, entity.getRole());
        statement.bindString(5, entity.getPhone());
        statement.bindString(6, entity.getPassword());
        if (entity.getPhotoUri() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getPhotoUri());
        }
        final int _tmp = entity.isApproved() ? 1 : 0;
        statement.bindLong(8, _tmp);
      }
    };
    this.__deletionAdapterOfFamilyPlan = new EntityDeletionOrUpdateAdapter<FamilyPlan>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `family_plans` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FamilyPlan entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__deletionAdapterOfPlanTask = new EntityDeletionOrUpdateAdapter<PlanTask>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `plan_tasks` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PlanTask entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__deletionAdapterOfFamilyMember = new EntityDeletionOrUpdateAdapter<FamilyMember>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `family_members` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FamilyMember entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfFamilyPlan = new EntityDeletionOrUpdateAdapter<FamilyPlan>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `family_plans` SET `id` = ?,`title` = ?,`description` = ?,`category` = ?,`targetDate` = ?,`status` = ?,`createdDate` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FamilyPlan entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getDescription());
        statement.bindString(4, entity.getCategory());
        statement.bindString(5, entity.getTargetDate());
        statement.bindString(6, entity.getStatus());
        statement.bindString(7, entity.getCreatedDate());
        statement.bindLong(8, entity.getId());
      }
    };
    this.__updateAdapterOfPlanTask = new EntityDeletionOrUpdateAdapter<PlanTask>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `plan_tasks` SET `id` = ?,`planId` = ?,`title` = ?,`description` = ?,`assignedMemberId` = ?,`assignedMemberName` = ?,`deadline` = ?,`status` = ?,`progressPhotoUri` = ?,`progressNotes` = ?,`targetItemsRaw` = ?,`completedTargetsRaw` = ?,`customWorkDone` = ?,`lastReminderMessage` = ?,`lastReminderTime` = ?,`needsAdminReview` = ?,`adminValuedPercentage` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PlanTask entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPlanId());
        statement.bindString(3, entity.getTitle());
        statement.bindString(4, entity.getDescription());
        statement.bindLong(5, entity.getAssignedMemberId());
        statement.bindString(6, entity.getAssignedMemberName());
        statement.bindString(7, entity.getDeadline());
        statement.bindString(8, entity.getStatus());
        if (entity.getProgressPhotoUri() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getProgressPhotoUri());
        }
        statement.bindString(10, entity.getProgressNotes());
        statement.bindString(11, entity.getTargetItemsRaw());
        statement.bindString(12, entity.getCompletedTargetsRaw());
        statement.bindString(13, entity.getCustomWorkDone());
        if (entity.getLastReminderMessage() == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.getLastReminderMessage());
        }
        if (entity.getLastReminderTime() == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, entity.getLastReminderTime());
        }
        final int _tmp = entity.getNeedsAdminReview() ? 1 : 0;
        statement.bindLong(16, _tmp);
        if (entity.getAdminValuedPercentage() == null) {
          statement.bindNull(17);
        } else {
          statement.bindLong(17, entity.getAdminValuedPercentage());
        }
        statement.bindLong(18, entity.getId());
      }
    };
    this.__updateAdapterOfFamilyMember = new EntityDeletionOrUpdateAdapter<FamilyMember>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `family_members` SET `id` = ?,`name` = ?,`relation` = ?,`role` = ?,`phone` = ?,`password` = ?,`photoUri` = ?,`isApproved` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FamilyMember entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getRelation());
        statement.bindString(4, entity.getRole());
        statement.bindString(5, entity.getPhone());
        statement.bindString(6, entity.getPassword());
        if (entity.getPhotoUri() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getPhotoUri());
        }
        final int _tmp = entity.isApproved() ? 1 : 0;
        statement.bindLong(8, _tmp);
        statement.bindLong(9, entity.getId());
      }
    };
    this.__preparedStmtOfDeletePlanById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM family_plans WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateTaskStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE plan_tasks SET status = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateTaskProgressWithPhoto = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE plan_tasks SET status = ?, progressPhotoUri = ?, progressNotes = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfSendTaskReminder = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE plan_tasks SET lastReminderMessage = ?, lastReminderTime = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfValueTaskPercentage = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE plan_tasks SET adminValuedPercentage = ?, needsAdminReview = 0 WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfApproveMember = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE family_members SET isApproved = 1 WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfRemapTaskMember = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE plan_tasks SET assignedMemberId = ? WHERE assignedMemberId = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertPlan(final FamilyPlan plan, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfFamilyPlan.insertAndReturnId(plan);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertTask(final PlanTask task, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfPlanTask.insertAndReturnId(task);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertChatMessage(final ChatMessage message,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfChatMessage.insertAndReturnId(message);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertMember(final FamilyMember member,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfFamilyMember.insertAndReturnId(member);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deletePlan(final FamilyPlan plan, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfFamilyPlan.handle(plan);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteTask(final PlanTask task, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPlanTask.handle(task);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteMember(final FamilyMember member,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfFamilyMember.handle(member);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updatePlan(final FamilyPlan plan, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfFamilyPlan.handle(plan);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTask(final PlanTask task, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPlanTask.handle(task);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateMember(final FamilyMember member,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfFamilyMember.handle(member);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deletePlanById(final long planId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeletePlanById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, planId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeletePlanById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTaskStatus(final long taskId, final String newStatus,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateTaskStatus.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, newStatus);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, taskId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateTaskStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTaskProgressWithPhoto(final long taskId, final String newStatus,
      final String photoUri, final String notes, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateTaskProgressWithPhoto.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, newStatus);
        _argIndex = 2;
        if (photoUri == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, photoUri);
        }
        _argIndex = 3;
        _stmt.bindString(_argIndex, notes);
        _argIndex = 4;
        _stmt.bindLong(_argIndex, taskId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateTaskProgressWithPhoto.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object sendTaskReminder(final long taskId, final String message, final String timeStr,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSendTaskReminder.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, message);
        _argIndex = 2;
        _stmt.bindString(_argIndex, timeStr);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, taskId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfSendTaskReminder.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object valueTaskPercentage(final long taskId, final int percentage,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfValueTaskPercentage.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, percentage);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, taskId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfValueTaskPercentage.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object approveMember(final long id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfApproveMember.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfApproveMember.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object remapTaskMember(final long oldMemberId, final long newMemberId,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfRemapTaskMember.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, newMemberId);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, oldMemberId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfRemapTaskMember.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PlanWithTasks>> getAllPlansWithTasks() {
    final String _sql = "SELECT * FROM family_plans ORDER BY id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"plan_tasks",
        "family_plans"}, new Callable<List<PlanWithTasks>>() {
      @Override
      @NonNull
      public List<PlanWithTasks> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
            final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
            final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
            final int _cursorIndexOfTargetDate = CursorUtil.getColumnIndexOrThrow(_cursor, "targetDate");
            final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
            final int _cursorIndexOfCreatedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "createdDate");
            final LongSparseArray<ArrayList<PlanTask>> _collectionTasks = new LongSparseArray<ArrayList<PlanTask>>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionTasks.containsKey(_tmpKey)) {
                _collectionTasks.put(_tmpKey, new ArrayList<PlanTask>());
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipplanTasksAscomWonganiFamilyplanningDataModelPlanTask(_collectionTasks);
            final List<PlanWithTasks> _result = new ArrayList<PlanWithTasks>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final PlanWithTasks _item;
              final FamilyPlan _tmpPlan;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final String _tmpTitle;
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              final String _tmpDescription;
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              final String _tmpCategory;
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
              final String _tmpTargetDate;
              _tmpTargetDate = _cursor.getString(_cursorIndexOfTargetDate);
              final String _tmpStatus;
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
              final String _tmpCreatedDate;
              _tmpCreatedDate = _cursor.getString(_cursorIndexOfCreatedDate);
              _tmpPlan = new FamilyPlan(_tmpId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpTargetDate,_tmpStatus,_tmpCreatedDate);
              final ArrayList<PlanTask> _tmpTasksCollection;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfId);
              _tmpTasksCollection = _collectionTasks.get(_tmpKey_1);
              _item = new PlanWithTasks(_tmpPlan,_tmpTasksCollection);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<PlanWithTasks> getPlanWithTasksById(final long planId) {
    final String _sql = "SELECT * FROM family_plans WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, planId);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"plan_tasks",
        "family_plans"}, new Callable<PlanWithTasks>() {
      @Override
      @Nullable
      public PlanWithTasks call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
            final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
            final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
            final int _cursorIndexOfTargetDate = CursorUtil.getColumnIndexOrThrow(_cursor, "targetDate");
            final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
            final int _cursorIndexOfCreatedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "createdDate");
            final LongSparseArray<ArrayList<PlanTask>> _collectionTasks = new LongSparseArray<ArrayList<PlanTask>>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionTasks.containsKey(_tmpKey)) {
                _collectionTasks.put(_tmpKey, new ArrayList<PlanTask>());
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipplanTasksAscomWonganiFamilyplanningDataModelPlanTask(_collectionTasks);
            final PlanWithTasks _result;
            if (_cursor.moveToFirst()) {
              final FamilyPlan _tmpPlan;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final String _tmpTitle;
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              final String _tmpDescription;
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
              final String _tmpCategory;
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
              final String _tmpTargetDate;
              _tmpTargetDate = _cursor.getString(_cursorIndexOfTargetDate);
              final String _tmpStatus;
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
              final String _tmpCreatedDate;
              _tmpCreatedDate = _cursor.getString(_cursorIndexOfCreatedDate);
              _tmpPlan = new FamilyPlan(_tmpId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpTargetDate,_tmpStatus,_tmpCreatedDate);
              final ArrayList<PlanTask> _tmpTasksCollection;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfId);
              _tmpTasksCollection = _collectionTasks.get(_tmpKey_1);
              _result = new PlanWithTasks(_tmpPlan,_tmpTasksCollection);
            } else {
              _result = null;
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<PlanTask>> getTasksForMember(final long memberId) {
    final String _sql = "SELECT * FROM plan_tasks WHERE assignedMemberId = ? ORDER BY deadline ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, memberId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"plan_tasks"}, new Callable<List<PlanTask>>() {
      @Override
      @NonNull
      public List<PlanTask> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPlanId = CursorUtil.getColumnIndexOrThrow(_cursor, "planId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfAssignedMemberId = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedMemberId");
          final int _cursorIndexOfAssignedMemberName = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedMemberName");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfProgressPhotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPhotoUri");
          final int _cursorIndexOfProgressNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "progressNotes");
          final int _cursorIndexOfTargetItemsRaw = CursorUtil.getColumnIndexOrThrow(_cursor, "targetItemsRaw");
          final int _cursorIndexOfCompletedTargetsRaw = CursorUtil.getColumnIndexOrThrow(_cursor, "completedTargetsRaw");
          final int _cursorIndexOfCustomWorkDone = CursorUtil.getColumnIndexOrThrow(_cursor, "customWorkDone");
          final int _cursorIndexOfLastReminderMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "lastReminderMessage");
          final int _cursorIndexOfLastReminderTime = CursorUtil.getColumnIndexOrThrow(_cursor, "lastReminderTime");
          final int _cursorIndexOfNeedsAdminReview = CursorUtil.getColumnIndexOrThrow(_cursor, "needsAdminReview");
          final int _cursorIndexOfAdminValuedPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "adminValuedPercentage");
          final List<PlanTask> _result = new ArrayList<PlanTask>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PlanTask _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPlanId;
            _tmpPlanId = _cursor.getLong(_cursorIndexOfPlanId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final long _tmpAssignedMemberId;
            _tmpAssignedMemberId = _cursor.getLong(_cursorIndexOfAssignedMemberId);
            final String _tmpAssignedMemberName;
            _tmpAssignedMemberName = _cursor.getString(_cursorIndexOfAssignedMemberName);
            final String _tmpDeadline;
            _tmpDeadline = _cursor.getString(_cursorIndexOfDeadline);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpProgressPhotoUri;
            if (_cursor.isNull(_cursorIndexOfProgressPhotoUri)) {
              _tmpProgressPhotoUri = null;
            } else {
              _tmpProgressPhotoUri = _cursor.getString(_cursorIndexOfProgressPhotoUri);
            }
            final String _tmpProgressNotes;
            _tmpProgressNotes = _cursor.getString(_cursorIndexOfProgressNotes);
            final String _tmpTargetItemsRaw;
            _tmpTargetItemsRaw = _cursor.getString(_cursorIndexOfTargetItemsRaw);
            final String _tmpCompletedTargetsRaw;
            _tmpCompletedTargetsRaw = _cursor.getString(_cursorIndexOfCompletedTargetsRaw);
            final String _tmpCustomWorkDone;
            _tmpCustomWorkDone = _cursor.getString(_cursorIndexOfCustomWorkDone);
            final String _tmpLastReminderMessage;
            if (_cursor.isNull(_cursorIndexOfLastReminderMessage)) {
              _tmpLastReminderMessage = null;
            } else {
              _tmpLastReminderMessage = _cursor.getString(_cursorIndexOfLastReminderMessage);
            }
            final String _tmpLastReminderTime;
            if (_cursor.isNull(_cursorIndexOfLastReminderTime)) {
              _tmpLastReminderTime = null;
            } else {
              _tmpLastReminderTime = _cursor.getString(_cursorIndexOfLastReminderTime);
            }
            final boolean _tmpNeedsAdminReview;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsAdminReview);
            _tmpNeedsAdminReview = _tmp != 0;
            final Integer _tmpAdminValuedPercentage;
            if (_cursor.isNull(_cursorIndexOfAdminValuedPercentage)) {
              _tmpAdminValuedPercentage = null;
            } else {
              _tmpAdminValuedPercentage = _cursor.getInt(_cursorIndexOfAdminValuedPercentage);
            }
            _item = new PlanTask(_tmpId,_tmpPlanId,_tmpTitle,_tmpDescription,_tmpAssignedMemberId,_tmpAssignedMemberName,_tmpDeadline,_tmpStatus,_tmpProgressPhotoUri,_tmpProgressNotes,_tmpTargetItemsRaw,_tmpCompletedTargetsRaw,_tmpCustomWorkDone,_tmpLastReminderMessage,_tmpLastReminderTime,_tmpNeedsAdminReview,_tmpAdminValuedPercentage);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<PlanTask>> getAllTasks() {
    final String _sql = "SELECT * FROM plan_tasks ORDER BY deadline ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"plan_tasks"}, new Callable<List<PlanTask>>() {
      @Override
      @NonNull
      public List<PlanTask> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPlanId = CursorUtil.getColumnIndexOrThrow(_cursor, "planId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfAssignedMemberId = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedMemberId");
          final int _cursorIndexOfAssignedMemberName = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedMemberName");
          final int _cursorIndexOfDeadline = CursorUtil.getColumnIndexOrThrow(_cursor, "deadline");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfProgressPhotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPhotoUri");
          final int _cursorIndexOfProgressNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "progressNotes");
          final int _cursorIndexOfTargetItemsRaw = CursorUtil.getColumnIndexOrThrow(_cursor, "targetItemsRaw");
          final int _cursorIndexOfCompletedTargetsRaw = CursorUtil.getColumnIndexOrThrow(_cursor, "completedTargetsRaw");
          final int _cursorIndexOfCustomWorkDone = CursorUtil.getColumnIndexOrThrow(_cursor, "customWorkDone");
          final int _cursorIndexOfLastReminderMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "lastReminderMessage");
          final int _cursorIndexOfLastReminderTime = CursorUtil.getColumnIndexOrThrow(_cursor, "lastReminderTime");
          final int _cursorIndexOfNeedsAdminReview = CursorUtil.getColumnIndexOrThrow(_cursor, "needsAdminReview");
          final int _cursorIndexOfAdminValuedPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "adminValuedPercentage");
          final List<PlanTask> _result = new ArrayList<PlanTask>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PlanTask _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPlanId;
            _tmpPlanId = _cursor.getLong(_cursorIndexOfPlanId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final long _tmpAssignedMemberId;
            _tmpAssignedMemberId = _cursor.getLong(_cursorIndexOfAssignedMemberId);
            final String _tmpAssignedMemberName;
            _tmpAssignedMemberName = _cursor.getString(_cursorIndexOfAssignedMemberName);
            final String _tmpDeadline;
            _tmpDeadline = _cursor.getString(_cursorIndexOfDeadline);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpProgressPhotoUri;
            if (_cursor.isNull(_cursorIndexOfProgressPhotoUri)) {
              _tmpProgressPhotoUri = null;
            } else {
              _tmpProgressPhotoUri = _cursor.getString(_cursorIndexOfProgressPhotoUri);
            }
            final String _tmpProgressNotes;
            _tmpProgressNotes = _cursor.getString(_cursorIndexOfProgressNotes);
            final String _tmpTargetItemsRaw;
            _tmpTargetItemsRaw = _cursor.getString(_cursorIndexOfTargetItemsRaw);
            final String _tmpCompletedTargetsRaw;
            _tmpCompletedTargetsRaw = _cursor.getString(_cursorIndexOfCompletedTargetsRaw);
            final String _tmpCustomWorkDone;
            _tmpCustomWorkDone = _cursor.getString(_cursorIndexOfCustomWorkDone);
            final String _tmpLastReminderMessage;
            if (_cursor.isNull(_cursorIndexOfLastReminderMessage)) {
              _tmpLastReminderMessage = null;
            } else {
              _tmpLastReminderMessage = _cursor.getString(_cursorIndexOfLastReminderMessage);
            }
            final String _tmpLastReminderTime;
            if (_cursor.isNull(_cursorIndexOfLastReminderTime)) {
              _tmpLastReminderTime = null;
            } else {
              _tmpLastReminderTime = _cursor.getString(_cursorIndexOfLastReminderTime);
            }
            final boolean _tmpNeedsAdminReview;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsAdminReview);
            _tmpNeedsAdminReview = _tmp != 0;
            final Integer _tmpAdminValuedPercentage;
            if (_cursor.isNull(_cursorIndexOfAdminValuedPercentage)) {
              _tmpAdminValuedPercentage = null;
            } else {
              _tmpAdminValuedPercentage = _cursor.getInt(_cursorIndexOfAdminValuedPercentage);
            }
            _item = new PlanTask(_tmpId,_tmpPlanId,_tmpTitle,_tmpDescription,_tmpAssignedMemberId,_tmpAssignedMemberName,_tmpDeadline,_tmpStatus,_tmpProgressPhotoUri,_tmpProgressNotes,_tmpTargetItemsRaw,_tmpCompletedTargetsRaw,_tmpCustomWorkDone,_tmpLastReminderMessage,_tmpLastReminderTime,_tmpNeedsAdminReview,_tmpAdminValuedPercentage);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ChatMessage>> getAllChatMessages() {
    final String _sql = "SELECT * FROM chat_messages ORDER BY id ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"chat_messages"}, new Callable<List<ChatMessage>>() {
      @Override
      @NonNull
      public List<ChatMessage> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSenderId = CursorUtil.getColumnIndexOrThrow(_cursor, "senderId");
          final int _cursorIndexOfSenderName = CursorUtil.getColumnIndexOrThrow(_cursor, "senderName");
          final int _cursorIndexOfSenderPhotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "senderPhotoUri");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final List<ChatMessage> _result = new ArrayList<ChatMessage>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ChatMessage _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpSenderId;
            _tmpSenderId = _cursor.getLong(_cursorIndexOfSenderId);
            final String _tmpSenderName;
            _tmpSenderName = _cursor.getString(_cursorIndexOfSenderName);
            final String _tmpSenderPhotoUri;
            if (_cursor.isNull(_cursorIndexOfSenderPhotoUri)) {
              _tmpSenderPhotoUri = null;
            } else {
              _tmpSenderPhotoUri = _cursor.getString(_cursorIndexOfSenderPhotoUri);
            }
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final String _tmpTimestamp;
            _tmpTimestamp = _cursor.getString(_cursorIndexOfTimestamp);
            _item = new ChatMessage(_tmpId,_tmpSenderId,_tmpSenderName,_tmpSenderPhotoUri,_tmpMessage,_tmpTimestamp);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<FamilyMember>> getAllApprovedMembers() {
    final String _sql = "SELECT * FROM family_members WHERE isApproved = 1 ORDER BY role ASC, name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"family_members"}, new Callable<List<FamilyMember>>() {
      @Override
      @NonNull
      public List<FamilyMember> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfRelation = CursorUtil.getColumnIndexOrThrow(_cursor, "relation");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final int _cursorIndexOfPhotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUri");
          final int _cursorIndexOfIsApproved = CursorUtil.getColumnIndexOrThrow(_cursor, "isApproved");
          final List<FamilyMember> _result = new ArrayList<FamilyMember>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FamilyMember _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpRelation;
            _tmpRelation = _cursor.getString(_cursorIndexOfRelation);
            final String _tmpRole;
            _tmpRole = _cursor.getString(_cursorIndexOfRole);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpPassword;
            _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            final String _tmpPhotoUri;
            if (_cursor.isNull(_cursorIndexOfPhotoUri)) {
              _tmpPhotoUri = null;
            } else {
              _tmpPhotoUri = _cursor.getString(_cursorIndexOfPhotoUri);
            }
            final boolean _tmpIsApproved;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsApproved);
            _tmpIsApproved = _tmp != 0;
            _item = new FamilyMember(_tmpId,_tmpName,_tmpRelation,_tmpRole,_tmpPhone,_tmpPassword,_tmpPhotoUri,_tmpIsApproved);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<FamilyMember>> getPendingMembers() {
    final String _sql = "SELECT * FROM family_members WHERE isApproved = 0 ORDER BY id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"family_members"}, new Callable<List<FamilyMember>>() {
      @Override
      @NonNull
      public List<FamilyMember> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfRelation = CursorUtil.getColumnIndexOrThrow(_cursor, "relation");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final int _cursorIndexOfPhotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUri");
          final int _cursorIndexOfIsApproved = CursorUtil.getColumnIndexOrThrow(_cursor, "isApproved");
          final List<FamilyMember> _result = new ArrayList<FamilyMember>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FamilyMember _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpRelation;
            _tmpRelation = _cursor.getString(_cursorIndexOfRelation);
            final String _tmpRole;
            _tmpRole = _cursor.getString(_cursorIndexOfRole);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpPassword;
            _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            final String _tmpPhotoUri;
            if (_cursor.isNull(_cursorIndexOfPhotoUri)) {
              _tmpPhotoUri = null;
            } else {
              _tmpPhotoUri = _cursor.getString(_cursorIndexOfPhotoUri);
            }
            final boolean _tmpIsApproved;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsApproved);
            _tmpIsApproved = _tmp != 0;
            _item = new FamilyMember(_tmpId,_tmpName,_tmpRelation,_tmpRole,_tmpPhone,_tmpPassword,_tmpPhotoUri,_tmpIsApproved);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<FamilyMember>> getAllMembers() {
    final String _sql = "SELECT * FROM family_members ORDER BY role ASC, name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"family_members"}, new Callable<List<FamilyMember>>() {
      @Override
      @NonNull
      public List<FamilyMember> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfRelation = CursorUtil.getColumnIndexOrThrow(_cursor, "relation");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final int _cursorIndexOfPhotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUri");
          final int _cursorIndexOfIsApproved = CursorUtil.getColumnIndexOrThrow(_cursor, "isApproved");
          final List<FamilyMember> _result = new ArrayList<FamilyMember>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FamilyMember _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpRelation;
            _tmpRelation = _cursor.getString(_cursorIndexOfRelation);
            final String _tmpRole;
            _tmpRole = _cursor.getString(_cursorIndexOfRole);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpPassword;
            _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            final String _tmpPhotoUri;
            if (_cursor.isNull(_cursorIndexOfPhotoUri)) {
              _tmpPhotoUri = null;
            } else {
              _tmpPhotoUri = _cursor.getString(_cursorIndexOfPhotoUri);
            }
            final boolean _tmpIsApproved;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsApproved);
            _tmpIsApproved = _tmp != 0;
            _item = new FamilyMember(_tmpId,_tmpName,_tmpRelation,_tmpRole,_tmpPhone,_tmpPassword,_tmpPhotoUri,_tmpIsApproved);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<FamilyMember> getMemberById(final long id) {
    final String _sql = "SELECT * FROM family_members WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"family_members"}, new Callable<FamilyMember>() {
      @Override
      @Nullable
      public FamilyMember call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfRelation = CursorUtil.getColumnIndexOrThrow(_cursor, "relation");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final int _cursorIndexOfPhotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUri");
          final int _cursorIndexOfIsApproved = CursorUtil.getColumnIndexOrThrow(_cursor, "isApproved");
          final FamilyMember _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpRelation;
            _tmpRelation = _cursor.getString(_cursorIndexOfRelation);
            final String _tmpRole;
            _tmpRole = _cursor.getString(_cursorIndexOfRole);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpPassword;
            _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            final String _tmpPhotoUri;
            if (_cursor.isNull(_cursorIndexOfPhotoUri)) {
              _tmpPhotoUri = null;
            } else {
              _tmpPhotoUri = _cursor.getString(_cursorIndexOfPhotoUri);
            }
            final boolean _tmpIsApproved;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsApproved);
            _tmpIsApproved = _tmp != 0;
            _result = new FamilyMember(_tmpId,_tmpName,_tmpRelation,_tmpRole,_tmpPhone,_tmpPassword,_tmpPhotoUri,_tmpIsApproved);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getAllMembersSync(final Continuation<? super List<FamilyMember>> $completion) {
    final String _sql = "SELECT * FROM family_members ORDER BY id ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<FamilyMember>>() {
      @Override
      @NonNull
      public List<FamilyMember> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfRelation = CursorUtil.getColumnIndexOrThrow(_cursor, "relation");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final int _cursorIndexOfPhotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUri");
          final int _cursorIndexOfIsApproved = CursorUtil.getColumnIndexOrThrow(_cursor, "isApproved");
          final List<FamilyMember> _result = new ArrayList<FamilyMember>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FamilyMember _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpRelation;
            _tmpRelation = _cursor.getString(_cursorIndexOfRelation);
            final String _tmpRole;
            _tmpRole = _cursor.getString(_cursorIndexOfRole);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpPassword;
            _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            final String _tmpPhotoUri;
            if (_cursor.isNull(_cursorIndexOfPhotoUri)) {
              _tmpPhotoUri = null;
            } else {
              _tmpPhotoUri = _cursor.getString(_cursorIndexOfPhotoUri);
            }
            final boolean _tmpIsApproved;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsApproved);
            _tmpIsApproved = _tmp != 0;
            _item = new FamilyMember(_tmpId,_tmpName,_tmpRelation,_tmpRole,_tmpPhone,_tmpPassword,_tmpPhotoUri,_tmpIsApproved);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getAllPlansSync(final Continuation<? super List<FamilyPlan>> $completion) {
    final String _sql = "SELECT * FROM family_plans ORDER BY id ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<FamilyPlan>>() {
      @Override
      @NonNull
      public List<FamilyPlan> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfTargetDate = CursorUtil.getColumnIndexOrThrow(_cursor, "targetDate");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfCreatedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "createdDate");
          final List<FamilyPlan> _result = new ArrayList<FamilyPlan>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FamilyPlan _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpTargetDate;
            _tmpTargetDate = _cursor.getString(_cursorIndexOfTargetDate);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpCreatedDate;
            _tmpCreatedDate = _cursor.getString(_cursorIndexOfCreatedDate);
            _item = new FamilyPlan(_tmpId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpTargetDate,_tmpStatus,_tmpCreatedDate);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getMemberCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM family_members";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }

  private void __fetchRelationshipplanTasksAscomWonganiFamilyplanningDataModelPlanTask(
      @NonNull final LongSparseArray<ArrayList<PlanTask>> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, true, (map) -> {
        __fetchRelationshipplanTasksAscomWonganiFamilyplanningDataModelPlanTask(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`planId`,`title`,`description`,`assignedMemberId`,`assignedMemberName`,`deadline`,`status`,`progressPhotoUri`,`progressNotes`,`targetItemsRaw`,`completedTargetsRaw`,`customWorkDone`,`lastReminderMessage`,`lastReminderTime`,`needsAdminReview`,`adminValuedPercentage` FROM `plan_tasks` WHERE `planId` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "planId");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfPlanId = 1;
      final int _cursorIndexOfTitle = 2;
      final int _cursorIndexOfDescription = 3;
      final int _cursorIndexOfAssignedMemberId = 4;
      final int _cursorIndexOfAssignedMemberName = 5;
      final int _cursorIndexOfDeadline = 6;
      final int _cursorIndexOfStatus = 7;
      final int _cursorIndexOfProgressPhotoUri = 8;
      final int _cursorIndexOfProgressNotes = 9;
      final int _cursorIndexOfTargetItemsRaw = 10;
      final int _cursorIndexOfCompletedTargetsRaw = 11;
      final int _cursorIndexOfCustomWorkDone = 12;
      final int _cursorIndexOfLastReminderMessage = 13;
      final int _cursorIndexOfLastReminderTime = 14;
      final int _cursorIndexOfNeedsAdminReview = 15;
      final int _cursorIndexOfAdminValuedPercentage = 16;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        final ArrayList<PlanTask> _tmpRelation = _map.get(_tmpKey);
        if (_tmpRelation != null) {
          final PlanTask _item_1;
          final long _tmpId;
          _tmpId = _cursor.getLong(_cursorIndexOfId);
          final long _tmpPlanId;
          _tmpPlanId = _cursor.getLong(_cursorIndexOfPlanId);
          final String _tmpTitle;
          _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
          final String _tmpDescription;
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
          final long _tmpAssignedMemberId;
          _tmpAssignedMemberId = _cursor.getLong(_cursorIndexOfAssignedMemberId);
          final String _tmpAssignedMemberName;
          _tmpAssignedMemberName = _cursor.getString(_cursorIndexOfAssignedMemberName);
          final String _tmpDeadline;
          _tmpDeadline = _cursor.getString(_cursorIndexOfDeadline);
          final String _tmpStatus;
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
          final String _tmpProgressPhotoUri;
          if (_cursor.isNull(_cursorIndexOfProgressPhotoUri)) {
            _tmpProgressPhotoUri = null;
          } else {
            _tmpProgressPhotoUri = _cursor.getString(_cursorIndexOfProgressPhotoUri);
          }
          final String _tmpProgressNotes;
          _tmpProgressNotes = _cursor.getString(_cursorIndexOfProgressNotes);
          final String _tmpTargetItemsRaw;
          _tmpTargetItemsRaw = _cursor.getString(_cursorIndexOfTargetItemsRaw);
          final String _tmpCompletedTargetsRaw;
          _tmpCompletedTargetsRaw = _cursor.getString(_cursorIndexOfCompletedTargetsRaw);
          final String _tmpCustomWorkDone;
          _tmpCustomWorkDone = _cursor.getString(_cursorIndexOfCustomWorkDone);
          final String _tmpLastReminderMessage;
          if (_cursor.isNull(_cursorIndexOfLastReminderMessage)) {
            _tmpLastReminderMessage = null;
          } else {
            _tmpLastReminderMessage = _cursor.getString(_cursorIndexOfLastReminderMessage);
          }
          final String _tmpLastReminderTime;
          if (_cursor.isNull(_cursorIndexOfLastReminderTime)) {
            _tmpLastReminderTime = null;
          } else {
            _tmpLastReminderTime = _cursor.getString(_cursorIndexOfLastReminderTime);
          }
          final boolean _tmpNeedsAdminReview;
          final int _tmp;
          _tmp = _cursor.getInt(_cursorIndexOfNeedsAdminReview);
          _tmpNeedsAdminReview = _tmp != 0;
          final Integer _tmpAdminValuedPercentage;
          if (_cursor.isNull(_cursorIndexOfAdminValuedPercentage)) {
            _tmpAdminValuedPercentage = null;
          } else {
            _tmpAdminValuedPercentage = _cursor.getInt(_cursorIndexOfAdminValuedPercentage);
          }
          _item_1 = new PlanTask(_tmpId,_tmpPlanId,_tmpTitle,_tmpDescription,_tmpAssignedMemberId,_tmpAssignedMemberName,_tmpDeadline,_tmpStatus,_tmpProgressPhotoUri,_tmpProgressNotes,_tmpTargetItemsRaw,_tmpCompletedTargetsRaw,_tmpCustomWorkDone,_tmpLastReminderMessage,_tmpLastReminderTime,_tmpNeedsAdminReview,_tmpAdminValuedPercentage);
          _tmpRelation.add(_item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }
}

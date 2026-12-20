package com.example.pr8fitnessroom.db

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.example.pr8fitnessroom.`data`.Converters
import com.example.pr8fitnessroom.`data`.Workout
import java.time.LocalDate
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class WorkoutDao_Impl(
  __db: RoomDatabase,
) : WorkoutDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfWorkout: EntityInsertAdapter<Workout>

  private val __converters: Converters = Converters()

  private val __deleteAdapterOfWorkout: EntityDeleteOrUpdateAdapter<Workout>

  private val __updateAdapterOfWorkout: EntityDeleteOrUpdateAdapter<Workout>
  init {
    this.__db = __db
    this.__insertAdapterOfWorkout = object : EntityInsertAdapter<Workout>() {
      protected override fun createQuery(): String = "INSERT OR ABORT INTO `workouts` (`id`,`trainerId`,`title`,`date`,`durationMin`) VALUES (nullif(?, 0),?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: Workout) {
        statement.bindLong(1, entity.id)
        statement.bindLong(2, entity.trainerId)
        statement.bindText(3, entity.title)
        val _tmp: String? = __converters.fromLocalDate(entity.date)
        if (_tmp == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmp)
        }
        statement.bindLong(5, entity.durationMin.toLong())
      }
    }
    this.__deleteAdapterOfWorkout = object : EntityDeleteOrUpdateAdapter<Workout>() {
      protected override fun createQuery(): String = "DELETE FROM `workouts` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Workout) {
        statement.bindLong(1, entity.id)
      }
    }
    this.__updateAdapterOfWorkout = object : EntityDeleteOrUpdateAdapter<Workout>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `workouts` SET `id` = ?,`trainerId` = ?,`title` = ?,`date` = ?,`durationMin` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Workout) {
        statement.bindLong(1, entity.id)
        statement.bindLong(2, entity.trainerId)
        statement.bindText(3, entity.title)
        val _tmp: String? = __converters.fromLocalDate(entity.date)
        if (_tmp == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmp)
        }
        statement.bindLong(5, entity.durationMin.toLong())
        statement.bindLong(6, entity.id)
      }
    }
  }

  public override suspend fun insert(item: Workout): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfWorkout.insertAndReturnId(_connection, item)
    _result
  }

  public override suspend fun insertAll(items: List<Workout>): List<Long> = performSuspending(__db, false, true) { _connection ->
    val _result: List<Long> = __insertAdapterOfWorkout.insertAndReturnIdsList(_connection, items)
    _result
  }

  public override suspend fun delete(item: Workout): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfWorkout.handle(_connection, item)
  }

  public override suspend fun update(item: Workout): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfWorkout.handle(_connection, item)
  }

  public override suspend fun getAll(): List<Workout> {
    val _sql: String = "SELECT * FROM workouts"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTrainerId: Int = getColumnIndexOrThrow(_stmt, "trainerId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDurationMin: Int = getColumnIndexOrThrow(_stmt, "durationMin")
        val _result: MutableList<Workout> = mutableListOf()
        while (_stmt.step()) {
          val _item: Workout
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTrainerId: Long
          _tmpTrainerId = _stmt.getLong(_columnIndexOfTrainerId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpDate: LocalDate
          val _tmp: String?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp = null
          } else {
            _tmp = _stmt.getText(_columnIndexOfDate)
          }
          val _tmp_1: LocalDate? = __converters.toLocalDate(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'java.time.LocalDate', but it was NULL.")
          } else {
            _tmpDate = _tmp_1
          }
          val _tmpDurationMin: Int
          _tmpDurationMin = _stmt.getLong(_columnIndexOfDurationMin).toInt()
          _item = Workout(_tmpId,_tmpTrainerId,_tmpTitle,_tmpDate,_tmpDurationMin)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getById(id: Long): Workout? {
    val _sql: String = "SELECT * FROM workouts WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTrainerId: Int = getColumnIndexOrThrow(_stmt, "trainerId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDurationMin: Int = getColumnIndexOrThrow(_stmt, "durationMin")
        val _result: Workout?
        if (_stmt.step()) {
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTrainerId: Long
          _tmpTrainerId = _stmt.getLong(_columnIndexOfTrainerId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpDate: LocalDate
          val _tmp: String?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp = null
          } else {
            _tmp = _stmt.getText(_columnIndexOfDate)
          }
          val _tmp_1: LocalDate? = __converters.toLocalDate(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'java.time.LocalDate', but it was NULL.")
          } else {
            _tmpDate = _tmp_1
          }
          val _tmpDurationMin: Int
          _tmpDurationMin = _stmt.getLong(_columnIndexOfDurationMin).toInt()
          _result = Workout(_tmpId,_tmpTrainerId,_tmpTitle,_tmpDate,_tmpDurationMin)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun findByTrainerId(trainerId: Long): List<Workout> {
    val _sql: String = "SELECT * FROM workouts WHERE trainerId = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, trainerId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTrainerId: Int = getColumnIndexOrThrow(_stmt, "trainerId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDurationMin: Int = getColumnIndexOrThrow(_stmt, "durationMin")
        val _result: MutableList<Workout> = mutableListOf()
        while (_stmt.step()) {
          val _item: Workout
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTrainerId: Long
          _tmpTrainerId = _stmt.getLong(_columnIndexOfTrainerId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpDate: LocalDate
          val _tmp: String?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp = null
          } else {
            _tmp = _stmt.getText(_columnIndexOfDate)
          }
          val _tmp_1: LocalDate? = __converters.toLocalDate(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'java.time.LocalDate', but it was NULL.")
          } else {
            _tmpDate = _tmp_1
          }
          val _tmpDurationMin: Int
          _tmpDurationMin = _stmt.getLong(_columnIndexOfDurationMin).toInt()
          _item = Workout(_tmpId,_tmpTrainerId,_tmpTitle,_tmpDate,_tmpDurationMin)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun findLongerThan(minDuration: Int): List<Workout> {
    val _sql: String = "SELECT * FROM workouts WHERE durationMin > ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, minDuration.toLong())
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTrainerId: Int = getColumnIndexOrThrow(_stmt, "trainerId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDurationMin: Int = getColumnIndexOrThrow(_stmt, "durationMin")
        val _result: MutableList<Workout> = mutableListOf()
        while (_stmt.step()) {
          val _item: Workout
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTrainerId: Long
          _tmpTrainerId = _stmt.getLong(_columnIndexOfTrainerId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpDate: LocalDate
          val _tmp: String?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp = null
          } else {
            _tmp = _stmt.getText(_columnIndexOfDate)
          }
          val _tmp_1: LocalDate? = __converters.toLocalDate(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'java.time.LocalDate', but it was NULL.")
          } else {
            _tmpDate = _tmp_1
          }
          val _tmpDurationMin: Int
          _tmpDurationMin = _stmt.getLong(_columnIndexOfDurationMin).toInt()
          _item = Workout(_tmpId,_tmpTrainerId,_tmpTitle,_tmpDate,_tmpDurationMin)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun sumDuration(): Int {
    val _sql: String = "SELECT COALESCE(SUM(durationMin), 0) FROM workouts"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun count(): Int {
    val _sql: String = "SELECT COUNT(*) FROM workouts"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun joinWorkoutsWithTrainers(): List<WorkoutWithTrainer> {
    val _sql: String = "SELECT workouts.id AS workoutId, workouts.title AS title, workouts.date AS date, workouts.durationMin AS durationMin, trainers.name AS trainerName FROM workouts INNER JOIN trainers ON workouts.trainerId = trainers.id ORDER BY workouts.id ASC"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfWorkoutId: Int = 0
        val _columnIndexOfTitle: Int = 1
        val _columnIndexOfDate: Int = 2
        val _columnIndexOfDurationMin: Int = 3
        val _columnIndexOfTrainerName: Int = 4
        val _result: MutableList<WorkoutWithTrainer> = mutableListOf()
        while (_stmt.step()) {
          val _item: WorkoutWithTrainer
          val _tmpWorkoutId: Long
          _tmpWorkoutId = _stmt.getLong(_columnIndexOfWorkoutId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpDate: String
          _tmpDate = _stmt.getText(_columnIndexOfDate)
          val _tmpDurationMin: Int
          _tmpDurationMin = _stmt.getLong(_columnIndexOfDurationMin).toInt()
          val _tmpTrainerName: String
          _tmpTrainerName = _stmt.getText(_columnIndexOfTrainerName)
          _item = WorkoutWithTrainer(_tmpWorkoutId,_tmpTitle,_tmpDate,_tmpDurationMin,_tmpTrainerName)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun observeAll(): Flow<List<Workout>> {
    val _sql: String = "SELECT * FROM workouts ORDER BY id ASC"
    return createFlow(__db, false, arrayOf("workouts")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTrainerId: Int = getColumnIndexOrThrow(_stmt, "trainerId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfDurationMin: Int = getColumnIndexOrThrow(_stmt, "durationMin")
        val _result: MutableList<Workout> = mutableListOf()
        while (_stmt.step()) {
          val _item: Workout
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTrainerId: Long
          _tmpTrainerId = _stmt.getLong(_columnIndexOfTrainerId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpDate: LocalDate
          val _tmp: String?
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmp = null
          } else {
            _tmp = _stmt.getText(_columnIndexOfDate)
          }
          val _tmp_1: LocalDate? = __converters.toLocalDate(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'java.time.LocalDate', but it was NULL.")
          } else {
            _tmpDate = _tmp_1
          }
          val _tmpDurationMin: Int
          _tmpDurationMin = _stmt.getLong(_columnIndexOfDurationMin).toInt()
          _item = Workout(_tmpId,_tmpTrainerId,_tmpTitle,_tmpDate,_tmpDurationMin)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}

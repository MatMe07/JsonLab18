package com.example.pr8fitnessroom.db

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.example.pr8fitnessroom.`data`.Converters
import com.example.pr8fitnessroom.`data`.Trainer
import com.example.pr8fitnessroom.`data`.TrainerLevel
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
public class TrainerDao_Impl(
  __db: RoomDatabase,
) : TrainerDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfTrainer: EntityInsertAdapter<Trainer>

  private val __converters: Converters = Converters()

  private val __deleteAdapterOfTrainer: EntityDeleteOrUpdateAdapter<Trainer>

  private val __updateAdapterOfTrainer: EntityDeleteOrUpdateAdapter<Trainer>
  init {
    this.__db = __db
    this.__insertAdapterOfTrainer = object : EntityInsertAdapter<Trainer>() {
      protected override fun createQuery(): String = "INSERT OR ABORT INTO `trainers` (`id`,`name`,`level`) VALUES (nullif(?, 0),?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: Trainer) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmp: String? = __converters.fromLevel(entity.level)
        if (_tmp == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmp)
        }
      }
    }
    this.__deleteAdapterOfTrainer = object : EntityDeleteOrUpdateAdapter<Trainer>() {
      protected override fun createQuery(): String = "DELETE FROM `trainers` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Trainer) {
        statement.bindLong(1, entity.id)
      }
    }
    this.__updateAdapterOfTrainer = object : EntityDeleteOrUpdateAdapter<Trainer>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `trainers` SET `id` = ?,`name` = ?,`level` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Trainer) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmp: String? = __converters.fromLevel(entity.level)
        if (_tmp == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmp)
        }
        statement.bindLong(4, entity.id)
      }
    }
  }

  public override suspend fun insert(item: Trainer): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfTrainer.insertAndReturnId(_connection, item)
    _result
  }

  public override suspend fun insertAll(items: List<Trainer>): List<Long> = performSuspending(__db, false, true) { _connection ->
    val _result: List<Long> = __insertAdapterOfTrainer.insertAndReturnIdsList(_connection, items)
    _result
  }

  public override suspend fun delete(item: Trainer): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfTrainer.handle(_connection, item)
  }

  public override suspend fun update(item: Trainer): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfTrainer.handle(_connection, item)
  }

  public override suspend fun getAll(): List<Trainer> {
    val _sql: String = "SELECT * FROM trainers"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfLevel: Int = getColumnIndexOrThrow(_stmt, "level")
        val _result: MutableList<Trainer> = mutableListOf()
        while (_stmt.step()) {
          val _item: Trainer
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpLevel: TrainerLevel
          val _tmp: String?
          if (_stmt.isNull(_columnIndexOfLevel)) {
            _tmp = null
          } else {
            _tmp = _stmt.getText(_columnIndexOfLevel)
          }
          val _tmp_1: TrainerLevel? = __converters.toLevel(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'com.example.pr8fitnessroom.`data`.TrainerLevel', but it was NULL.")
          } else {
            _tmpLevel = _tmp_1
          }
          _item = Trainer(_tmpId,_tmpName,_tmpLevel)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getById(id: Long): Trainer? {
    val _sql: String = "SELECT * FROM trainers WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfLevel: Int = getColumnIndexOrThrow(_stmt, "level")
        val _result: Trainer?
        if (_stmt.step()) {
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpLevel: TrainerLevel
          val _tmp: String?
          if (_stmt.isNull(_columnIndexOfLevel)) {
            _tmp = null
          } else {
            _tmp = _stmt.getText(_columnIndexOfLevel)
          }
          val _tmp_1: TrainerLevel? = __converters.toLevel(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'com.example.pr8fitnessroom.`data`.TrainerLevel', but it was NULL.")
          } else {
            _tmpLevel = _tmp_1
          }
          _result = Trainer(_tmpId,_tmpName,_tmpLevel)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun findByName(name: String): Trainer? {
    val _sql: String = "SELECT * FROM trainers WHERE name = ? LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, name)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfLevel: Int = getColumnIndexOrThrow(_stmt, "level")
        val _result: Trainer?
        if (_stmt.step()) {
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpLevel: TrainerLevel
          val _tmp: String?
          if (_stmt.isNull(_columnIndexOfLevel)) {
            _tmp = null
          } else {
            _tmp = _stmt.getText(_columnIndexOfLevel)
          }
          val _tmp_1: TrainerLevel? = __converters.toLevel(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'com.example.pr8fitnessroom.`data`.TrainerLevel', but it was NULL.")
          } else {
            _tmpLevel = _tmp_1
          }
          _result = Trainer(_tmpId,_tmpName,_tmpLevel)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun findByLevel(level: TrainerLevel): List<Trainer> {
    val _sql: String = "SELECT * FROM trainers WHERE level = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: String? = __converters.fromLevel(level)
        if (_tmp == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, _tmp)
        }
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfLevel: Int = getColumnIndexOrThrow(_stmt, "level")
        val _result: MutableList<Trainer> = mutableListOf()
        while (_stmt.step()) {
          val _item: Trainer
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpLevel: TrainerLevel
          val _tmp_1: String?
          if (_stmt.isNull(_columnIndexOfLevel)) {
            _tmp_1 = null
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfLevel)
          }
          val _tmp_2: TrainerLevel? = __converters.toLevel(_tmp_1)
          if (_tmp_2 == null) {
            error("Expected NON-NULL 'com.example.pr8fitnessroom.`data`.TrainerLevel', but it was NULL.")
          } else {
            _tmpLevel = _tmp_2
          }
          _item = Trainer(_tmpId,_tmpName,_tmpLevel)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun count(): Int {
    val _sql: String = "SELECT COUNT(*) FROM trainers"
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

  public override fun observeAll(): Flow<List<Trainer>> {
    val _sql: String = "SELECT * FROM trainers ORDER BY id ASC"
    return createFlow(__db, false, arrayOf("trainers")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfLevel: Int = getColumnIndexOrThrow(_stmt, "level")
        val _result: MutableList<Trainer> = mutableListOf()
        while (_stmt.step()) {
          val _item: Trainer
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpLevel: TrainerLevel
          val _tmp: String?
          if (_stmt.isNull(_columnIndexOfLevel)) {
            _tmp = null
          } else {
            _tmp = _stmt.getText(_columnIndexOfLevel)
          }
          val _tmp_1: TrainerLevel? = __converters.toLevel(_tmp)
          if (_tmp_1 == null) {
            error("Expected NON-NULL 'com.example.pr8fitnessroom.`data`.TrainerLevel', but it was NULL.")
          } else {
            _tmpLevel = _tmp_1
          }
          _item = Trainer(_tmpId,_tmpName,_tmpLevel)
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

package com.example.mysupermarketlist.data.local

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.provider.BaseColumns
import com.example.mysupermarketlist.domain.model.ListWithSubtitleAdapter

class ToDoDatabaseHelper(context: Context) {

    private val dbHelper = ToDoDbHelper(context)

    fun addToDatabase(title: String, date: Long?) {
        val db = dbHelper.writableDatabase

        val values = ContentValues().apply {
            put(ToDoList.ToDoEntry.COLUMN_NAME_TITLE, title)
            put(ToDoList.ToDoEntry.COLUMN_NAME_DATE, date)
            put(ToDoList.ToDoEntry.COLUMN_NAME_ISCHECKED, 0)
        }

        db?.insert(ToDoList.ToDoEntry.TABLE_NAME, null, values)
    }

    fun readFromDatabase(): MutableList<ListWithSubtitleAdapter.ListItemWithSubtitle> {
        val db = dbHelper.readableDatabase

        val cursor = db.query(
            ToDoList.ToDoEntry.TABLE_NAME,
            null,
            null,
            null,
            null,
            null,
            null
        )

        val idIndex = cursor.getColumnIndexOrThrow("_id")
        val titleIndex = cursor.getColumnIndexOrThrow(ToDoList.ToDoEntry.COLUMN_NAME_TITLE)
        val subtitleIndex = cursor.getColumnIndexOrThrow(ToDoList.ToDoEntry.COLUMN_NAME_DATE)
        val checkedIndex = cursor.getColumnIndexOrThrow(ToDoList.ToDoEntry.COLUMN_NAME_ISCHECKED)


        val items = mutableListOf<ListWithSubtitleAdapter.ListItemWithSubtitle>()

        while (cursor.moveToNext()) {
            val id = cursor.getLong(idIndex)
            val title = cursor.getString(titleIndex)
            val subtitle = cursor.getLong(subtitleIndex) // ✅ timestamp
            val isChecked = cursor.getInt(checkedIndex) == 1

            items.add(ListWithSubtitleAdapter.ListItemWithSubtitle(id, title, subtitle, isChecked))
        }

        cursor.close()
        return items
    }

    fun deleteFromDatabase(){
        val db = dbHelper.writableDatabase

        db.delete(
            ToDoList.ToDoEntry.TABLE_NAME,
            "${ToDoList.ToDoEntry.COLUMN_NAME_ISCHECKED} = ?",
            arrayOf("1")
        )
    }


    fun deleteItem(item: ListWithSubtitleAdapter.ListItemWithSubtitle) {
        val db = dbHelper.writableDatabase

        db.delete(
            ToDoList.ToDoEntry.TABLE_NAME,
            "_id = ?",
            arrayOf(item.id.toString())
        )
    }


    fun updateItemSubtitleDatabase(item: ListWithSubtitleAdapter.ListItemWithSubtitle) {
        val db = dbHelper.writableDatabase

        val values = ContentValues().apply {
            put(ToDoList.ToDoEntry.COLUMN_NAME_TITLE, item.title)
            put(ToDoList.ToDoEntry.COLUMN_NAME_DATE, item.date)
            put(ToDoList.ToDoEntry.COLUMN_NAME_ISCHECKED, item.isChecked)
        }

        db.update(
            ToDoList.ToDoEntry.TABLE_NAME,
            values,
            "_id = ?",
            arrayOf(item.id.toString())
        )
    }


    fun updateItemCheckDatabase(item: ListWithSubtitleAdapter.ListItemWithSubtitle){
        val db = dbHelper.writableDatabase

        val values = ContentValues().apply {
            put(ToDoList.ToDoEntry.COLUMN_NAME_ISCHECKED, item.isChecked)
        }

        db.update(
            ToDoList.ToDoEntry.TABLE_NAME,
            values,
            "${ToDoList.ToDoEntry.COLUMN_NAME_TITLE} = ?",
            arrayOf(item.title)
        )
    }

    object ToDoList {
        object ToDoEntry : BaseColumns {
            const val TABLE_NAME = "todo"
            const val COLUMN_NAME_TITLE = "title"
            const val COLUMN_NAME_DATE = "subtitle"
            const val COLUMN_NAME_ISCHECKED = "ischecked"
        }
    }

    class ToDoDbHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
        override fun onCreate(db: SQLiteDatabase) {
            val sqlCreateEntries = "CREATE TABLE ${ToDoList.ToDoEntry.TABLE_NAME} (" +
                    "_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "${ToDoList.ToDoEntry.COLUMN_NAME_TITLE} TEXT," +
                    "${ToDoList.ToDoEntry.COLUMN_NAME_DATE} INTEGER," +
                    "${ToDoList.ToDoEntry.COLUMN_NAME_ISCHECKED} INTEGER" +
                    ")"

            db.execSQL(sqlCreateEntries)
        }

        override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
            if (oldVersion < 2) {
                db.execSQL(
                    "ALTER TABLE ${ToDoList.ToDoEntry.TABLE_NAME} " +
                            "ADD COLUMN ${ToDoList.ToDoEntry.COLUMN_NAME_DATE} TEXT"
                )
            }

            if (oldVersion < 3) {
                db.execSQL(
                    "ALTER TABLE ${ToDoList.ToDoEntry.TABLE_NAME} " +
                            "ADD COLUMN _id INTEGER"
                )
            }

        }

        override fun onDowngrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
            onUpgrade(db, oldVersion, newVersion)
        }

        companion object {
            const val DATABASE_VERSION = 3
            const val DATABASE_NAME = "ToDo.db"
        }
    }
}
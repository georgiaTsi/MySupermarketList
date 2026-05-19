package com.example.mysupermarketlist.data.local

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.provider.BaseColumns
import com.example.mysupermarketlist.domain.model.ListWithSubtitleAdapter

class ToDoDatabaseHelper(context: Context) {

    private val dbHelper = ToDoDbHelper(context)

    fun addToDatabase(title: String, subtitle: String) {
        //Gets the data repository in write mode
        val db = dbHelper.writableDatabase

        //Create a new map of values, where column names are the keys
        val values = ContentValues().apply {
            put(ToDoList.ToDoEntry.COLUMN_NAME_TITLE, title)
            put(ToDoList.ToDoEntry.COLUMN_NAME_SUBTITLE, subtitle)
            put(ToDoList.ToDoEntry.COLUMN_NAME_ISCHECKED, false)
        }

        //Insert the new row, returning the primary key value of the new row
        db?.insert(ToDoList.ToDoEntry.TABLE_NAME, null, values)
    }

    fun readFromDatabase() : MutableList<ListWithSubtitleAdapter.ListItem> {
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

        val titleIndex = cursor.getColumnIndexOrThrow(ToDoList.ToDoEntry.COLUMN_NAME_TITLE)
        val subtitleIndex = cursor.getColumnIndexOrThrow(ToDoList.ToDoEntry.COLUMN_NAME_SUBTITLE)
        val checkedIndex = cursor.getColumnIndexOrThrow(ToDoList.ToDoEntry.COLUMN_NAME_ISCHECKED)

        val items = mutableListOf<ListWithSubtitleAdapter.ListItem>()
        while(cursor.moveToNext()){
            val title: String = cursor.getString(titleIndex)

            val subtitle = if (!cursor.isNull(subtitleIndex)) {
                cursor.getString(subtitleIndex)
            } else {
                ""
            }

            val isChecked = cursor.getInt(checkedIndex) == 1

            items.add(ListWithSubtitleAdapter.ListItem(title, subtitle, isChecked))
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

    fun updateItemSubtitleDatabase(item: ListWithSubtitleAdapter.ListItem) {
        val db = dbHelper.writableDatabase

        val values = ContentValues().apply {
            put(ToDoList.ToDoEntry.COLUMN_NAME_TITLE, item.title)
            put(ToDoList.ToDoEntry.COLUMN_NAME_SUBTITLE, item.subtitle)
            put(ToDoList.ToDoEntry.COLUMN_NAME_ISCHECKED, item.isChecked)
        }

        db.update(
            ToDoList.ToDoEntry.TABLE_NAME,
            values,
            "${ToDoList.ToDoEntry.COLUMN_NAME_TITLE} = ?",
            arrayOf(item.title)
        )
    }


    fun updateItemCheckDatabase(item: ListWithSubtitleAdapter.ListItem){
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
            const val COLUMN_NAME_SUBTITLE = "subtitle"
            const val COLUMN_NAME_ISCHECKED = "ischecked"
        }
    }

    class ToDoDbHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
        override fun onCreate(db: SQLiteDatabase) {
            val sqlCreateEntries = "CREATE TABLE ${ToDoList.ToDoEntry.TABLE_NAME} (" +
                    "${ToDoList.ToDoEntry.COLUMN_NAME_TITLE} TEXT," +
                    "${ToDoList.ToDoEntry.COLUMN_NAME_SUBTITLE} TEXT," +
                    "${ToDoList.ToDoEntry.COLUMN_NAME_ISCHECKED} BOOLEAN" +
                    ")"

            db.execSQL(sqlCreateEntries)
        }

        override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
            if (oldVersion < 2) {
                db.execSQL(
                    "ALTER TABLE ${ToDoList.ToDoEntry.TABLE_NAME} " +
                            "ADD COLUMN ${ToDoList.ToDoEntry.COLUMN_NAME_SUBTITLE} TEXT"
                )
            }
        }

        override fun onDowngrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
            onUpgrade(db, oldVersion, newVersion)
        }

        companion object {
            const val DATABASE_VERSION = 2
            const val DATABASE_NAME = "ToDo.db"
        }
    }
}
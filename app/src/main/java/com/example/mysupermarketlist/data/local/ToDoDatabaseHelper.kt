package com.example.mysupermarketlist.data.local

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.provider.BaseColumns
import com.example.mysupermarketlist.domain.model.ListAdapter

class ToDoDatabaseHelper(private val context: Context) {

    val dbHelper = ToDoDbHelper(context)

    fun addToDatabase(title: String){
        //Gets the data repository in write mode
        val db = dbHelper.writableDatabase

        //Create a new map of values, where column names are the keys
        val values = ContentValues().apply {
            put(ToDoList.ToDoEntry.COLUMMN_NAME_TITLE, title)
            put(ToDoList.ToDoEntry.COLUMN_NAME_ISCHECKED, false)
        }

        //Insert the new row, returning the primary key value of the new row
        db?.insert(ToDoList.ToDoEntry.TABLE_NAME, null, values)
    }

    fun readFromDatabase() : MutableList<ListAdapter.ListItem> {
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

        val titleIndex = cursor.getColumnIndexOrThrow(ToDoList.ToDoEntry.COLUMMN_NAME_TITLE)
        val checkedIndex = cursor.getColumnIndexOrThrow(ToDoList.ToDoEntry.COLUMN_NAME_ISCHECKED)

        val items = mutableListOf<ListAdapter.ListItem>()
        while(cursor.moveToNext()){
            val title: String = cursor.getString(titleIndex)
            val isChecked = cursor.getInt(checkedIndex) == 1

            items.add(ListAdapter.ListItem(title, isChecked))
        }
        cursor.close()

        return items
    }

    fun deleteFromDatabase(){
        val db = dbHelper.writableDatabase

        db.delete(
            ToDoList.ToDoEntry.TABLE_NAME,
            "${ToDoList.ToDoEntry.COLUMN_NAME_ISCHECKED} = ?",
            arrayOf("1") // true = 1 στο SQLite
        )
    }

    fun updateDatabase(item: ListAdapter.ListItem){
        val db = dbHelper.writableDatabase

        val values = ContentValues().apply {
            put(ToDoList.ToDoEntry.COLUMN_NAME_ISCHECKED, item.isChecked)
        }

        db.update(
            ToDoList.ToDoEntry.TABLE_NAME,
            values,
            "${ToDoList.ToDoEntry.COLUMMN_NAME_TITLE} = ?",
            arrayOf(item.title)
        )
    }

    object ToDoList {
        object ToDoEntry : BaseColumns {
            const val TABLE_NAME = "todo"
            const val COLUMMN_NAME_TITLE = "title"
            const val COLUMN_NAME_ISCHECKED = "ischecked"
        }
    }

    class ToDoDbHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION){
        override fun onCreate(db: SQLiteDatabase){
            val sqlCreateEntries = "CREATE TABLE ${ToDoList.ToDoEntry.TABLE_NAME} (" +
                    "${ToDoList.ToDoEntry.COLUMMN_NAME_TITLE} TEXT," +
                    "${ToDoList.ToDoEntry.COLUMN_NAME_ISCHECKED} BOOLEAN" +
                    ")"

            db.execSQL(sqlCreateEntries)
        }

        override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
            val sqlDeleteEntries = "DROP TABLE IF EXISTS ${ToDoList.ToDoEntry.TABLE_NAME}"

            db.execSQL(sqlDeleteEntries)
            onCreate(db)
        }

        override fun onDowngrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
            onUpgrade(db, oldVersion, newVersion)
        }

        companion object {
            const val DATABASE_VERSION = 1
            const val DATABASE_NAME = "ToDo.db"
        }
    }
}
package com.example.mysupermarketlist.data.local

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ListDatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        val createLists = """
            CREATE TABLE $TABLE_LIST (
                $COL_LIST_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_LIST_TITLE TEXT NOT NULL
            )
        """.trimIndent()

        val createItems = """
            CREATE TABLE $TABLE_ITEM (
                $COL_ITEM_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_ITEM_LIST_ID INTEGER,
                $COL_ITEM_TITLE TEXT NOT NULL,
                $COL_ITEM_CHECKED INTEGER DEFAULT 0,
                FOREIGN KEY($COL_ITEM_LIST_ID) REFERENCES $TABLE_LIST($COL_LIST_ID) ON DELETE CASCADE
            )
        """.trimIndent()

        db.execSQL(createLists)
        db.execSQL(createItems)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_ITEM")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_LIST")
        onCreate(db)
    }


    // =========================
    // LIST CRUD
    // =========================

    fun insertList(title: String): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_LIST_TITLE, title)
        }
        return db.insert(TABLE_LIST, null, values)
    }


    fun getAllLists(): List<Pair<Long, String>> {
        val db = readableDatabase
        val result = mutableListOf<Pair<Long, String>>()

        val cursor = db.rawQuery("SELECT * FROM $TABLE_LIST", null)
        cursor.use {
            while (it.moveToNext()) {
                val id = it.getLong(it.getColumnIndexOrThrow(COL_LIST_ID))
                val title = it.getString(it.getColumnIndexOrThrow(COL_LIST_TITLE))
                result.add(id to title)
            }
        }
        return result
    }

    fun updateList(id: Long, newTitle: String) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_LIST_TITLE, newTitle)
        }
        db.update(TABLE_LIST, values, "$COL_LIST_ID=?", arrayOf(id.toString()))
    }

    fun deleteList(id: Long) {
        val db = writableDatabase
        db.delete(TABLE_LIST, "$COL_LIST_ID=?", arrayOf(id.toString()))
    }

    // =========================
    // ITEM CRUD
    // =========================

    fun insertItem(listId: Long, title: String, isChecked: Boolean): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_ITEM_LIST_ID, listId)
            put(COL_ITEM_TITLE, title)
            put(COL_ITEM_CHECKED, if (isChecked) 1 else 0)
        }
        return db.insert(TABLE_ITEM, null, values)
    }

    fun getItemsByList(listId: Long): List<Triple<Long, String, Boolean>> {
        val db = readableDatabase
        val result = mutableListOf<Triple<Long, String, Boolean>>()

        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_ITEM WHERE $COL_ITEM_LIST_ID=?",
            arrayOf(listId.toString())
        )

        cursor.use {
            while (it.moveToNext()) {
                val id = it.getLong(it.getColumnIndexOrThrow(COL_ITEM_ID))
                val title = it.getString(it.getColumnIndexOrThrow(COL_ITEM_TITLE))
                val checked = it.getInt(it.getColumnIndexOrThrow(COL_ITEM_CHECKED)) == 1

                result.add(Triple(id, title, checked))
            }
        }
        return result
    }

    fun updateItem(id: Long, title: String, isChecked: Boolean) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_ITEM_TITLE, title)
            put(COL_ITEM_CHECKED, if (isChecked) 1 else 0)
        }
        db.update(TABLE_ITEM, values, "$COL_ITEM_ID=?", arrayOf(id.toString()))
    }

    fun updateItemChecked(id: Long, isChecked: Boolean) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_ITEM_CHECKED, if (isChecked) 1 else 0)
        }
        db.update(TABLE_ITEM, values, "$COL_ITEM_ID=?", arrayOf(id.toString()))
    }

    fun deleteItem(id: Long) {
        val db = writableDatabase
        db.delete(TABLE_ITEM, "$COL_ITEM_ID=?", arrayOf(id.toString()))
    }

    fun renameList(id: Long, title: String) {
        val db = writableDatabase

        val values = ContentValues().apply {
            put(COL_LIST_TITLE, title)
        }

        db.update(
            TABLE_LIST,
            values,
            "$COL_LIST_ID=?",
            arrayOf(id.toString())
        )
    }

    companion object {
        const val DATABASE_VERSION = 1
        const val DATABASE_NAME = "List.db"
    }
}

const val DB_NAME = "lists.db"
const val DB_VERSION = 1

const val TABLE_LIST = "lists"
const val TABLE_ITEM = "items"

// Lists
const val COL_LIST_ID = "id"
const val COL_LIST_TITLE = "title"

// Items
const val COL_ITEM_ID = "id"
const val COL_ITEM_LIST_ID = "list_id"
const val COL_ITEM_TITLE = "title"
const val COL_ITEM_CHECKED = "isChecked"
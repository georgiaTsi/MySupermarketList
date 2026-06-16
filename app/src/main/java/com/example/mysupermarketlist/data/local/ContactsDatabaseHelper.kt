package com.example.mysupermarketlist.data.local

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.provider.BaseColumns
import com.example.mysupermarketlist.data.model.Contacts

class ContactsDatabaseHelper (context: Context) {
    private val dbHelper = ContactsDbHelper(context)

    fun updateDatabase(item: Contacts) {
        val db = dbHelper.writableDatabase

        val values = ContentValues().apply {
            put("id", 1)
            put(ContactsList.ContactsEntry.COLUMN_NAME_RIGHT, item.right)
            put(ContactsList.ContactsEntry.COLUMN_NAME_LEFT, item.left)
            put(ContactsList.ContactsEntry.COLUMN_NAME_LAST_UPDATED_DATE, item.lastUpdatedDate)
        }

        db.insertWithOnConflict(
            ContactsList.ContactsEntry.TABLE_NAME,
            null,
            values,
            SQLiteDatabase.CONFLICT_REPLACE
        )
    }

    fun readFromDatabase(): Contacts? {
        val db = dbHelper.readableDatabase

        val cursor = db.query(
            ContactsList.ContactsEntry.TABLE_NAME,
            null,
            "id = ?",
            arrayOf("1"),
            null,
            null,
            null
        )

        val rightIndex = cursor.getColumnIndexOrThrow(ContactsList.ContactsEntry.COLUMN_NAME_RIGHT)
        val leftIndex = cursor.getColumnIndexOrThrow(ContactsList.ContactsEntry.COLUMN_NAME_LEFT)
        val lastUpdatedDateIndex = cursor.getColumnIndexOrThrow(ContactsList.ContactsEntry.COLUMN_NAME_LAST_UPDATED_DATE)

        var item: Contacts? = null

        if (cursor.moveToFirst()) {
            val right = cursor.getLong(rightIndex)
            val left = cursor.getLong(leftIndex)
            val lastUpdatedDate = cursor.getLong(lastUpdatedDateIndex)

            item = Contacts(right, left, lastUpdatedDate)
        }

        cursor.close()
        if (item != null)
            return item
        else
            return null
    }

    object ContactsList {
        object ContactsEntry : BaseColumns {
            const val TABLE_NAME = "contacts"
            const val COLUMN_NAME_RIGHT = "right"
            const val COLUMN_NAME_LEFT = "left"
            const val COLUMN_NAME_LAST_UPDATED_DATE = "lastUpdatedDate"
        }
    }

    class ContactsDbHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
        override fun onCreate(db: SQLiteDatabase) {
            val sqlCreateEntries = """
            CREATE TABLE ${ContactsList.ContactsEntry.TABLE_NAME} (
                id INTEGER PRIMARY KEY CHECK (id = 1),
                ${ContactsList.ContactsEntry.COLUMN_NAME_RIGHT} INTEGER,
                ${ContactsList.ContactsEntry.COLUMN_NAME_LEFT} INTEGER,
                ${ContactsList.ContactsEntry.COLUMN_NAME_LAST_UPDATED_DATE} INTEGER
            )
        """.trimIndent()

            db.execSQL(sqlCreateEntries)
        }

        override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
            TODO("Not yet implemented")
        }

        companion object {
            const val DATABASE_VERSION = 1
            const val DATABASE_NAME = "Contacts.db"
        }
    }
}
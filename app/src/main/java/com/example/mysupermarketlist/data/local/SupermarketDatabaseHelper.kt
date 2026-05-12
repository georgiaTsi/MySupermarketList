package com.example.mysupermarketlist.data.local

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.provider.BaseColumns
import com.example.mysupermarketlist.domain.model.ListAdapter

class SupermarketDatabaseHelper(private val context: Context) {

    val dbHelper = SupermarketDbHelper(context)

    fun addToDatabase(title: String, isOther: Boolean){
        //Gets the data repository in write mode
        val db = dbHelper.writableDatabase

        //Create a new map of values, where column names are the keys
        val values = ContentValues().apply {
            put(SupermarketList.SupermarketEntry.COLUMMN_NAME_TITLE, title)
            put(SupermarketList.SupermarketEntry.COLUMN_NAME_ISCHECKED, false)
            put(SupermarketList.SupermarketEntry.COLUMN_NAME_ISFIRST, if (isOther) 1 else 0)
        }

        //Insert the new row, returning the primary key value of the new row
        db?.insert(SupermarketList.SupermarketEntry.TABLE_NAME, null, values)
    }

    fun readFromDatabase() : MutableList<ListAdapter.ListItem> {
        val db = dbHelper.readableDatabase

        val cursor = db.query(
            SupermarketList.SupermarketEntry.TABLE_NAME,
            null,
            "${SupermarketList.SupermarketEntry.COLUMN_NAME_ISFIRST} = ?",
            arrayOf("1"),
            null,
            null,
            null
        )

        val titleIndex = cursor.getColumnIndexOrThrow(SupermarketList.SupermarketEntry.COLUMMN_NAME_TITLE)
        val checkedIndex = cursor.getColumnIndexOrThrow(SupermarketList.SupermarketEntry.COLUMN_NAME_ISCHECKED)

        val items = mutableListOf<ListAdapter.ListItem>()
        while(cursor.moveToNext()){
            val title: String = cursor.getString(titleIndex)
            val isChecked = cursor.getInt(checkedIndex) == 1

            items.add(ListAdapter.ListItem(title, isChecked))
        }
        cursor.close()

        return items
    }

    fun readFromDatabaseOther() : MutableList<ListAdapter.ListItem> {
        val db = dbHelper.readableDatabase

        val cursor = db.query(
            SupermarketList.SupermarketEntry.TABLE_NAME,
            null,
            "${SupermarketList.SupermarketEntry.COLUMN_NAME_ISFIRST} = ?",
            arrayOf("0"),
            null,
            null,
            null
        )

        val items = mutableListOf<ListAdapter.ListItem>()

        val titleIndex = cursor.getColumnIndexOrThrow(SupermarketList.SupermarketEntry.COLUMMN_NAME_TITLE)
        val checkedIndex = cursor.getColumnIndexOrThrow(SupermarketList.SupermarketEntry.COLUMN_NAME_ISCHECKED)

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
            SupermarketList.SupermarketEntry.TABLE_NAME,
            "${SupermarketList.SupermarketEntry.COLUMN_NAME_ISCHECKED} = ?",
            arrayOf("1") // true = 1 στο SQLite
        )
    }

    fun updateDatabase(item: ListAdapter.ListItem){
        val db = dbHelper.writableDatabase

        val values = ContentValues().apply {
            put(SupermarketList.SupermarketEntry.COLUMN_NAME_ISCHECKED, item.isChecked)
        }

        db.update(
            SupermarketList.SupermarketEntry.TABLE_NAME,
            values,
            "${SupermarketList.SupermarketEntry.COLUMMN_NAME_TITLE} = ?",
            arrayOf(item.title)
        )
    }

    object SupermarketList {
        object SupermarketEntry : BaseColumns {
            const val TABLE_NAME = "supermarket"
            const val COLUMMN_NAME_TITLE = "title"
            const val COLUMN_NAME_ISCHECKED = "ischecked"
            const val COLUMN_NAME_ISFIRST = "isfirst"
        }
    }

    class SupermarketDbHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION){
        override fun onCreate(db: SQLiteDatabase){
            val sqlCreateEntries = "CREATE TABLE ${SupermarketList.SupermarketEntry.TABLE_NAME} (" +
                    "${SupermarketList.SupermarketEntry.COLUMMN_NAME_TITLE} TEXT," +
                    "${SupermarketList.SupermarketEntry.COLUMN_NAME_ISCHECKED} BOOLEAN," +
                    "${SupermarketList.SupermarketEntry.COLUMN_NAME_ISFIRST} BOOLEAN)"

            db.execSQL(sqlCreateEntries)
        }

        override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
            val sqlDeleteEntries = "DROP TABLE IF EXISTS ${SupermarketList.SupermarketEntry.TABLE_NAME}"

            db.execSQL(sqlDeleteEntries)
            onCreate(db)
        }

        override fun onDowngrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
            onUpgrade(db, oldVersion, newVersion)
        }

        companion object {
            const val DATABASE_VERSION = 1
            const val DATABASE_NAME = "Supermarket.db"
        }
    }
}
package com.example.mysupermarketlist.data.repository

import android.content.Context
import com.example.mysupermarketlist.data.model.Link
import com.example.mysupermarketlist.data.model.LinkRaw
import com.example.mysupermarketlist.data.model.Recipe
import com.example.mysupermarketlist.data.model.RecipeRaw
import com.example.mysupermarketlist.data.model.StepItem
import com.example.mysupermarketlist.domain.model.ListAdapter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class LinksRepository(private val context: Context) {

    fun loadLinks(): List<Link> {
        val json = context.assets.open("links.json")
            .bufferedReader()
            .use { it.readText() }

        val type = object : TypeToken<List<LinkRaw>>() {}.type
        val rawLinks: List<LinkRaw> = Gson().fromJson(json, type)

        return rawLinks.map { raw ->
            Link(
                title = raw.title,
                url = raw.url
            )
        }
    }
}
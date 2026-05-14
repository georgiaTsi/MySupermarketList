package com.example.mysupermarketlist.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.mysupermarketlist.data.model.Link
import com.example.mysupermarketlist.data.repository.LinksRepository

class LinksViewModel
    (private val repository: LinksRepository) : ViewModel() {

    var links = mutableStateListOf<Link>()
        private set

    init {
        links.addAll(repository.loadLinks())
    }
}
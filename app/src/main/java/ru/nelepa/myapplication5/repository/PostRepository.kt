package ru.nelepa.myapplication5.repository

import androidx.lifecycle.LiveData
import ru.nelepa.myapplication5.dto.Post

interface PostRepository {
    fun getAll(): LiveData<List<Post>>
    fun likeById(id: Long)
    fun shareById(id: Long)
    fun increaseViews(id: Long)
    fun save(post: Post)        // для создания и обновления
    fun removeById(id: Long)     // для удаления
}


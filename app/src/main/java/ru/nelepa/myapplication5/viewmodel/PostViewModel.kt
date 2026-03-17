package ru.nelepa.myapplication5.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import ru.nelepa.myapplication5.dto.Post
import ru.nelepa.myapplication5.repository.PostRepository
import ru.nelepa.myapplication5.repository.PostRepositoryInMemoryImpl

class PostViewModel : ViewModel() {

    private val repository: PostRepository = PostRepositoryInMemoryImpl()

    val data: LiveData<List<Post>> = repository.getAll()

    fun likeById(id: Long) = repository.likeById(id)

    fun shareById(id: Long) = repository.shareById(id)

    fun increaseViews(id: Long) = repository.increaseViews(id)
}


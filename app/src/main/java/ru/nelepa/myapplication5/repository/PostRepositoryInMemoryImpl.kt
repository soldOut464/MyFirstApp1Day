package ru.nelepa.myapplication5.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import ru.nelepa.myapplication5.dto.Post

class PostRepositoryInMemoryImpl : PostRepository {

    // Теперь это список, а не один пост
    private var posts = listOf(
        Post(
            id = 1,
            author = " Компьютерный клуб: 5k ELO",
            content = " Киберспортивный клуб 5k ELO, расположенный в живописном районе Санкт-Петербурга по адресу Борцовая улица, дом 95. Здесь вас ждут комфортные условия и передовые технологии, позволяющие наслаждаться любимыми играми на максимальных настройках графики.",
            published = "21 мая в 18:36",
            likedByMe = false,
            likes = 999,
            shares = 25,
            views = 5700
        ),
        Post(
            id = 2,
            author = "Android Dev",
            content = " К-клуб приглашает геймеров погрузиться в мир виртуальных приключений!",
            published = "22 мая в 10:15",
            likedByMe = false,
            likes = 342,
            shares = 89,
            views = 2300
        ),
        Post(
            id = 3,
            author = "Kotlin Weekly",
            content = " Создай свою игровую легенду в современном ПК-клубе с мощными компьютерами и комфортным интерьером.",
            published = "23 мая в 09:42",
            likedByMe = true,
            likes = 1250,
            shares = 420,
            views = 8900
        ),
        Post(
            id = 4,
            author = "Google I/O",
            content = " ПК-клуб — идеальное место для турниров, встреч с друзьями и незабываемых игровых сессий.",
            published = "20 мая в 20:00",
            likedByMe = false,
            likes = 5678,
            shares = 1234,
            views = 45000
        )
    )

    private val _data = MutableLiveData(posts)

    override fun getAll(): LiveData<List<Post>> = _data

    override fun likeById(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(
                    likedByMe = !post.likedByMe,
                    likes = if (post.likedByMe) post.likes - 1 else post.likes + 1
                )
            } else {
                post
            }
        }
        _data.value = posts
    }

    override fun shareById(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(shares = post.shares + 1)
            } else {
                post
            }
        }
        _data.value = posts
    }

    override fun increaseViews(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(views = post.views + 1)
            } else {
                post
            }
        }
        _data.value = posts
    }
}


package ru.nelepa.myapplication5.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import ru.nelepa.myapplication5.dto.Post
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PostRepositoryInMemoryImpl : PostRepository {

    // Счетчик для генерации ID
    private var nextId = 5L

    // Текущий пользователь (для демонстрации)
    private val currentUserId = 1L
    private val currentUserName = "Я"

    private var posts = listOf(
        Post(
            id = 1,
            author = "Киберспортивный клуб 5k ELO",
            authorId = 2,
            content = " «В нашем ПК-клубе — топовое железо и самые свежие игры. Здесь можно не только поиграть, но и найти новых друзей по интересам. Атмосфера уюта и драйва ждёт каждого, кто хочет провести время с пользой и удовольствием. Загляните к нам после учёбы или работы!",
            published = "21 мая в 18:36",
            likedByMe = false,
            likes = 999,
            shares = 25,
            views = 5700
        ),
        Post(
            id = 2,
            author = "Киберспортивный клуб 5k ELO",
            authorId = 2,
            content = " «Хотите испытать себя в турнирах? У нас регулярно проходят соревнования по популярным играм с крутыми призами. Присоединяйтесь к команде или бросьте вызов друзьям в честном поединке. Покажите, на что вы способны, и почувствуйте вкус настоящей киберспортивной борьбы!\n",
            published = "20 мая в 18:36",
            likedByMe = false,
            likes = 1050,
            shares = 30,
            views = 2400
        ),
        Post(
            id = 3,
            author = "Киберспортивный клуб 5k ELO",
            authorId = 2,
            content = " «Не знаете, во что поиграть с друзьями? Мы подскажем лучшие кооперативные игры для компании любого размера. Веселье, командный дух и море эмоций гарантированы! Собирайте команду и приходите за порцией отличного настроения.",
            published = "19 мая в 18:36",
            likedByMe = false,
            likes = 999,
            shares = 25,
            views = 5700
        ),
        Post(
            id = 4,
            author = "Киберспортивный клуб 5k ELO",
            authorId = 2,
            content = " «В ПК-клубе можно не только играть, но и учиться новому: от основ стриминга до киберспортивных стратегий. Прокачивайте навыки в дружелюбной обстановке вместе с единомышленниками. Наши администраторы всегда готовы помочь советом или подсказать лайфхаки.",
            published = "21 мая в 18:36",
            likedByMe = false,
            likes = 999,
            shares = 25,
            views = 5700
        ),
        Post(
            id = 5,
            author = "Киберспортивный клуб 5k ELO",
            authorId = 2,
            content = " «У нас всегда чисто, комфортно и есть всё для отличного отдыха: от удобных кресел до вкусных закусок. Забудьте о домашних заботах и просто наслаждайтесь игрой. Приходите, чтобы расслабиться после напряжённого дня в компании друзей.",
            published = "21 мая в 18:36",
            likedByMe = false,
            likes = 999,
            shares = 25,
            views = 5700
        ),
        Post(
            id = 6,
            author = "Киберспортивный клуб 5k ELO",
            authorId = 2,
            content = "ПК-клуб — это место, где рождаются команды. Вместе вы сможете пройти самые сложные рейды, победить в турнирах и разделить радость победы. Объединяйтесь ради общей цели и создавайте свою легенду!",
            published = "21 мая в 18:36",
            likedByMe = false,
            likes = 999,
            shares = 25,
            views = 5700
        ),
        Post(
            id = 7,
            author = "Киберспортивный клуб 5k ELO",
            authorId = 2,
            content = " Новичок в мире игр? Не беда! Наши администраторы помогут разобраться с правилами, подберут игру по душе и научат основам. Добро пожаловать в нашу большую геймерскую семью — здесь рады всем!",
            published = "21 мая в 18:36",
            likedByMe = false,
            likes = 999,
            shares = 25,
            views = 5700
        ),
        Post(
            id = 8,
            author = "5K Club",
            authorId = 3,
            content = "У нас есть всё для незабываемого дня рождения или вечеринки: игровые станции, турниры и праздничная атмосфера. Подарите себе и друзьям яркие эмоции и море впечатлений! Мы поможем организовать праздник вашей мечты.",
            published = "22 мая в 10:15",
            likedByMe = false,
            likes = 342,
            shares = 89,
            views = 2300
        ),
        Post(
            id = 9,
            author = "5K Club",
            authorId = 4,
            content = "В ПК-клубе можно не только играть, но и смотреть стримы, обсуждать новинки индустрии и просто общаться. Это настоящий центр геймерской культуры в вашем городе. Здесь всегда интересно, шумно и весело!",
            published = "23 мая в 09:42",
            likedByMe = true,
            likes = 1250,
            shares = 420,
            views = 8900
        ),
        Post(
            id = 10,
            author = "5K Club",
            authorId = 5,
            content = "Хотите отдохнуть от рутины? Загляните к нам на пару часов: окунитесь в мир виртуальных приключений и зарядитесь позитивом. Мы всегда рады гостям и готовы сделать ваш вечер особенным. До встречи за клавиатурой!",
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

    override fun save(post: Post) {
        if (post.id == 0L) {
            // Создание нового поста
            val newPost = post.copy(
                id = nextId++,
                author = currentUserName,
                authorId = currentUserId,
                published = formatDate(Date()),
                likedByMe = false,
                likes = 0,
                shares = 0,
                views = 0
            )
            posts = listOf(newPost) + posts
        } else {
            // Обновление существующего поста
            posts = posts.map { existingPost ->
                if (existingPost.id == post.id) {
                    // Сохраняем автора, дату и счетчики, обновляем только контент
                    existingPost.copy(content = post.content)
                } else {
                    existingPost
                }
            }
        }
        _data.value = posts
    }

    override fun removeById(id: Long) {
        posts = posts.filter { it.id != id }
        _data.value = posts
    }

    private fun formatDate(date: Date): String {
        val format = SimpleDateFormat("d MMM в HH:mm", Locale("ru"))
        return format.format(date)
    }
}



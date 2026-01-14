package com.ayub.khosa.newsapplication.data.repository

import com.ayub.khosa.newsapplication.data.local.NewsDatabase
import com.ayub.khosa.newsapplication.data.remote.NewsAPIServices
import com.ayub.khosa.newsapplication.domain.model.Article
import com.ayub.khosa.newsapplication.domain.repository.NewsRepo

class NewsRepoImpl(
    private val newsAPIServices: NewsAPIServices,
    private val newsDatabase: NewsDatabase
) : NewsRepo {

    override suspend fun getAllNews(category: String) =
        newsAPIServices.getAllNews(category = category)


    override suspend fun getNewsByName(q: String) =
        newsAPIServices.getNewsByName(q)


    override suspend fun insertNews(article: Article) {
        newsDatabase.newsDao().insertNews(article)
    }

    override suspend fun deleteNews(article: Article) {
        newsDatabase.newsDao().deleteNews(article)
    }

    override suspend fun getAllNewsFavorite()=
        newsDatabase.newsDao().getAllNewsFavorite()
}
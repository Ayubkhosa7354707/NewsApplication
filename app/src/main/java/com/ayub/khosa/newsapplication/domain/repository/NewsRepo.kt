package com.ayub.khosa.newsapplication.domain.repository

import com.ayub.khosa.newsapplication.domain.model.Article
import com.ayub.khosa.newsapplication.domain.model.News

interface  NewsRepo {

    suspend fun getAllNews(
        category: String
    ): News

    suspend fun getNewsByName(
        q: String
    ): News


    suspend fun insertNews(article: Article)

    suspend fun deleteNews(article: Article)

    suspend fun getAllNewsFavorite():List<Article>
}
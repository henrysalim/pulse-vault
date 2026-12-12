package com.example.pulsevault.core.domain.repository

import com.example.pulsevault.core.domain.model.Article
import com.example.pulsevault.core.domain.util.AppResult
import com.example.pulsevault.core.domain.util.DataError
import kotlinx.coroutines.flow.Flow

interface IArticleRepository {
  fun observeArticles(query: String = "", bookmarkedOnly: Boolean = false): Flow<List<Article>>

  fun observeArticleById(articleId: String): Flow<Article?>

  suspend fun syncArticles(): AppResult<Unit, DataError>

  suspend fun toggleBookmark(articleId: String): AppResult<Unit, DataError.Local>

  suspend fun savePersonalNote(articleId: String, note: String?): AppResult<Unit, DataError.Local>
}
package com.example.pulsevault.core.data.mapper

import com.example.pulsevault.core.data.local.entity.ArticleEntity
import com.example.pulsevault.core.domain.model.Article

fun ArticleEntity.toDomain(): Article = Article(
  id = id,
  title = title,
  summary = summary,
  sourceName = sourceName,
  articleUrl = articleUrl,
  imageUrl = imageUrl,
  publishedAtMillis = publishedAtMillis,
  isBookmarked = isBookmarked,
  personalNote = personalNote,
)

fun Article.toEntity(): ArticleEntity = ArticleEntity(
  id = id,
  title = title,
  summary = summary,
  sourceName = sourceName,
  articleUrl = articleUrl,
  imageUrl = imageUrl,
  publishedAtMillis = publishedAtMillis,
  isBookmarked = isBookmarked,
  personalNote = personalNote,
)
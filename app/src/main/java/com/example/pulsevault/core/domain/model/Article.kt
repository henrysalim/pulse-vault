package com.example.pulsevault.core.domain.model

data class Article(
  val id: String,
  val title: String,
  val summary: String,
  val sourceName: String,
  val articleUrl: String,
  val imageUrl: String?,
  val publishedAtMillis: Long,
  val isBookmarked: Boolean = false,
  val personalNote: String? = null,
)
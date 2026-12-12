package com.example.pulsevault.core.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
  tableName = "articles",
  indices = [Index(value = ["published_at_millis"]), Index(value = ["is_bookmarked"])]
) data class ArticleEntity(
  @PrimaryKey @ColumnInfo(name = "id") val id: String,
  @ColumnInfo(name = "title") val title: String,
  @ColumnInfo(name = "summary") val summary: String,
  @ColumnInfo(name = "source_name") val sourceName: String,
  @ColumnInfo(name = "article_url") val articleUrl: String,
  @ColumnInfo(name = "image_url") val imageUrl: String?,
  @ColumnInfo(name = "published_at_millis") val publishedAtMillis: Long,
  @ColumnInfo(name = "is_bookmarked") val isBookmarked: Boolean = false,
  @ColumnInfo(name = "personal_note") val personalNote: String? = null,
)
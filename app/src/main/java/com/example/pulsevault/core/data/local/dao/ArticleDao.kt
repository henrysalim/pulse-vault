package com.example.pulsevault.core.data.local.dao

import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.pulsevault.core.data.local.entity.ArticleEntity
import kotlinx.coroutines.flow.Flow

@Dao interface ArticleDao {

  @Query(
    """
      SELECT * FROM articles
      WHERE (:bookmarkedOnly = 0 OR is_bookmarked = 1)
      AND (
      :query = ''
      OR title LIKE '%' || :query || '%'
      OR summary LIKE '%' || :query || '%'
      OR source_name LIKE '%' || :query || '%'
      )
      ORDER BY published_at_millis DESC
    """
  ) fun observeArticles(query: String, bookmarkedOnly: Boolean): Flow<List<ArticleEntity>>

  @Query("SELECT * FROM articles WHERE id = :articleId LIMIT 1")
  fun observeArticleById(articleId: String): Flow<ArticleEntity?>

  @Query(
    """
      UPDATE articles
      SET is_bookmarked = NOT is_bookmarked
      WHERE id = :articleId
    """
  ) suspend fun toggleBookmark(articleId: String): Int

  @Query(
    """
      UPDATE articles
      SET personal_note = :note
      WHERE id = :articleId
    """
  ) suspend fun updatePersonalNote(articleId: String, note: String?): Int

  @Insert(onConflict = OnConflictStrategy.IGNORE)
  suspend fun insertArticlesIgnoreConflicts(articles: List<ArticleEntity>): List<Long>

  @Update(entity = ArticleEntity::class)
  suspend fun updateArticleContents(updates: List<ArticleContentUpdate>)

  @Transaction suspend fun upsertRemoteArticles(articles: List<ArticleEntity>) {
    val insertResults = insertArticlesIgnoreConflicts(articles)
    val updates = articles.mapIndexedNotNull { index, article ->
      if (insertResults[index] == -1L) {
        ArticleContentUpdate(
          id = article.id,
          title = article.title,
          summary = article.summary,
          sourceName = article.sourceName,
          articleUrl = article.articleUrl,
          imageUrl = article.imageUrl,
          publishedAtMillis = article.publishedAtMillis
        )
      } else {
        null
      }
    }
    if (updates.isNotEmpty()) updateArticleContents(updates)
  }
}

data class ArticleContentUpdate(
  @ColumnInfo(name = "id") val id: String,
  @ColumnInfo(name = "title") val title: String,
  @ColumnInfo(name = "summary") val summary: String,
  @ColumnInfo(name = "source_name") val sourceName: String,
  @ColumnInfo(name = "article_url") val articleUrl: String,
  @ColumnInfo(name = "image_url") val imageUrl: String?,
  @ColumnInfo(name = "published_at_millis") val publishedAtMillis: Long,
)
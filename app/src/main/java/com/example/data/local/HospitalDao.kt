package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HospitalDao {
  @Query("SELECT * FROM booked_tokens ORDER BY bookedAtMillis DESC")
  fun observeBookedTokens(): Flow<List<BookedTokenEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertToken(token: BookedTokenEntity): Long

  @Query("UPDATE booked_tokens SET currentServingToken = :newCurrent WHERE id = :tokenId")
  suspend fun updateCurrentServingToken(tokenId: Int, newCurrent: Int)

  @Query("DELETE FROM booked_tokens WHERE id = :tokenId")
  suspend fun deleteToken(tokenId: Int)

  @Query("SELECT * FROM patient_feedback ORDER BY submittedAtMillis DESC")
  fun observeFeedback(): Flow<List<FeedbackEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertFeedback(feedback: FeedbackEntity): Long

  @Query("SELECT * FROM document_checklist")
  fun observeChecklist(): Flow<List<DocumentChecklistEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertChecklistState(item: DocumentChecklistEntity)
}

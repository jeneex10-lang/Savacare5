package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
  entities = [
    BookedTokenEntity::class,
    FeedbackEntity::class,
    DocumentChecklistEntity::class,
  ],
  version = 1,
  exportSchema = false,
)
abstract class HospitalDatabase : RoomDatabase() {
  abstract fun hospitalDao(): HospitalDao

  companion object {
    @Volatile
    private var INSTANCE: HospitalDatabase? = null

    fun getInstance(context: Context): HospitalDatabase {
      return INSTANCE ?: synchronized(this) {
        INSTANCE ?: Room.databaseBuilder(
          context.applicationContext,
          HospitalDatabase::class.java,
          "sevacare_hospital.db",
        ).build().also { INSTANCE = it }
      }
    }
  }
}

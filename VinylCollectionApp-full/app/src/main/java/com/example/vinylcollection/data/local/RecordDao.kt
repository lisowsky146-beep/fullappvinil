package com.example.vinylcollection.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.vinylcollection.data.model.VinylRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface RecordDao {
    @Query("SELECT * FROM records ORDER BY artist COLLATE NOCASE ASC, album COLLATE NOCASE ASC")
    fun getAll(): Flow<List<VinylRecord>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(record: VinylRecord)

    @Update
    suspend fun update(record: VinylRecord)

    @Delete
    suspend fun delete(record: VinylRecord)
}

package com.posttest4.formkewarganegaraan

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WargaDao {
    @Insert
    suspend fun insert(warga: Warga)

    @Query("SELECT * FROM warga ORDER BY id DESC")
    fun getAllWarga(): Flow<List<Warga>> // Menggunakan Flow untuk Observasi data real-time

    @Query("DELETE FROM warga")
    suspend fun deleteAll()
}
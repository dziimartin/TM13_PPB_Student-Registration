package com.example.tm13_studentregistration.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface SiswaDao {

    @Insert
    fun insertSiswa(siswa: Siswa)

    @Update
    fun updateSiswa(siswa: Siswa)

    @Delete
    fun deleteSiswa(siswa: Siswa)

    @Query("SELECT * FROM siswa ORDER BY id DESC")
    fun getAllSiswa(): Flow<List<Siswa>>
}

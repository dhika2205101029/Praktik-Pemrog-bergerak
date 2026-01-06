package com.example.praktik.migrasi_modul7.db

import androidx.room.*
import com.example.praktik.migrasi_modul7.entity.StudentEntity

@Dao
interface StudentDao {

    @Query("SELECT * FROM students ORDER BY id DESC")
    fun getAll(): List<StudentEntity>

    @Insert
    fun insert(student: StudentEntity)

    @Update
    fun update(student: StudentEntity)

    @Delete
    fun delete(student: StudentEntity)
}

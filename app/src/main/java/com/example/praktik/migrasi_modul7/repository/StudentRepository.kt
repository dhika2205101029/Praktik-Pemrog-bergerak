package com.example.praktik.migrasi_modul7.repository

import android.content.Context
import com.example.praktik.migrasi_modul7.db.AppDatabase
import com.example.praktik.migrasi_modul7.entity.StudentEntity

class StudentRepository(context: Context) {

    private val dao = AppDatabase.getInstance(context).studentDao()

    fun getAll(): List<StudentEntity> = dao.getAll()

    fun insert(name: String, age: Int) {
        dao.insert(StudentEntity(name = name, age = age))
    }

    fun update(student: StudentEntity) {
        dao.update(student)
    }

    fun delete(student: StudentEntity) {
        dao.delete(student)
    }
}

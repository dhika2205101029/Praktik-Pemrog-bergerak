package com.example.praktik.tugas_room.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.praktik.R
import com.example.praktik.migrasi_modul7.db.AppDatabase
import com.example.praktik.migrasi_modul7.entity.StudentEntity

class StudentRoomActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_room)

        val db = AppDatabase.getInstance(this)
        val dao = db.studentDao()

        // INSERT
        dao.insert(StudentEntity(name = "Budi", nim = "123456"))

        // READ
        val data = dao.getAll()
        data.forEach {
            println("${it.id} - ${it.name} - ${it.nim}")
        }
    }
}

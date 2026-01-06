package com.example.praktik.modul7.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.praktik.R
import com.example.praktik.modul7.model.Student

class StudentAdapter(
    private val students: MutableList<Student>,
    private val onEdit: OnEditClickListener,
    private val onDelete: OnDeleteClickListener
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

//    karena dari awal saya memakai java, maka saya tambahkan fun interface supaya java bisa memanggil
    fun interface OnEditClickListener {
        fun onEdit(student: Student)
    }

    fun interface OnDeleteClickListener {
        fun onDelete(student: Student)
    }

    class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvAge: TextView = itemView.findViewById(R.id.tvAge)
        val btnEdit: Button = itemView.findViewById(R.id.btnEdit)
        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = students[position]
        holder.tvName.text = student.name
        holder.tvAge.text = "Umur: ${student.age}"

        holder.btnEdit.setOnClickListener {
            onEdit.onEdit(student)
        }

        holder.btnDelete.setOnClickListener {
            onDelete.onDelete(student)
        }
    }

    override fun getItemCount(): Int = students.size

    fun updateData(newData: List<Student>) {
        students.clear()
        students.addAll(newData)
        notifyDataSetChanged()
    }
}

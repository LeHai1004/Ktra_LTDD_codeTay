package com.ute.app_hai

import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var edtMaQuay: EditText
    private lateinit var edtHoTen: EditText
    private lateinit var edtSoLuot: EditText
    private lateinit var txtDangChon: TextView
    private lateinit var adapter: TheLuotAdapter
    private val danhSach = mutableListOf<TheLuot>()
    private var boDemMa_2213 = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        edtMaQuay = findViewById(R.id.edtMaQuay)
        edtHoTen = findViewById(R.id.edtHoTen)
        edtSoLuot = findViewById(R.id.edtSoLuot)
        txtDangChon = findViewById(R.id.txtDangChon)

        val rvThe = findViewById<RecyclerView>(R.id.rvThe)
        val btnThem = findViewById<Button>(R.id.btnThem)
        adapter = TheLuotAdapter(danhSach) { }
        rvThe.layoutManager = LinearLayoutManager(this)
        rvThe.adapter = adapter
        btnThem.setOnClickListener { themThe_2213() }
    }

    private fun themThe_2213() {
        val ten = edtHoTen.text.toString().chuanHoaTen_2213()
        val soLuot = edtSoLuot.text.toString()
            .trim().toIntOrNull() ?: 0
        val tenOk = ten.length in 2..40
        val luotOk = soLuot in 1..9
        if (!tenOk) edtHoTen.error = "Họ tên 2-40 ký tự"
        if (!luotOk) edtSoLuot.error = "Lượt gốc 1-9"
        if (!tenOk || !luotOk) return
        boDemMa_2213++
        val the = TheLuot(
            maThe_2213 = QuyTacThe_2213.taoMaThe_2213(boDemMa_2213),
            hoTen_2213 = ten,
            soLuot_2213 = soLuot,
            tenVietTat_2213 = ten.vietTatTen_2213(),
            nhomLuot_2213 = QuyTacThe_2213.phanLoai_2213(soLuot)
        )
        danhSach.add(the)
        adapter.notifyItemInserted(danhSach.size - 1)
        edtHoTen.text.clear()
        edtSoLuot.text.clear()
        edtHoTen.error = null
        edtSoLuot.error = null
    }
}
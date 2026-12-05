package com.ute.app_hai

import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
class MainActivity : AppCompatActivity() {
    private lateinit var edtMaQuay: EditText
    private lateinit var edtHoTen: EditText
    private lateinit var edtSoLuot: EditText
    private lateinit var txtDangChon: TextView
    private lateinit var edtMaDich: EditText
    private lateinit var edtSoXuLy: EditText
    private lateinit var edtGhiChu: EditText
    private lateinit var txtTong: TextView
    private lateinit var adapter: TheLuotAdapter
    private val danhSach = mutableListOf<TheLuot>()
    private var boDemMa_2213 = 0

    private var maDangChon_2213: String? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        edtMaQuay = findViewById(R.id.edtMaQuay)
        edtHoTen = findViewById(R.id.edtHoTen)
        edtSoLuot = findViewById(R.id.edtSoLuot)
        txtDangChon = findViewById(R.id.txtDangChon)

        val rvThe = findViewById<RecyclerView>(R.id.rvThe)
        val btnThem = findViewById<Button>(R.id.btnThem)
        adapter = TheLuotAdapter(danhSach) { ma ->
            chonThe_2213(ma)
        }
        rvThe.layoutManager = LinearLayoutManager(this)
        rvThe.adapter = adapter
        btnThem.setOnClickListener { themThe_2213() }
        edtMaDich = findViewById(R.id.edtMaDich)
        edtSoXuLy = findViewById(R.id.edtSoXuLy)
        edtGhiChu = findViewById(R.id.edtGhiChu)
        txtTong = findViewById(R.id.txtTong)
        val btnXuLy = findViewById<Button>(R.id.btnXuLy)
        btnXuLy.setOnClickListener { chuyenLuot_2213() }
        capNhatTong_2213()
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
        capNhatTong_2213()
        edtHoTen.text.clear()
        edtSoLuot.text.clear()
        edtHoTen.error = null
        edtSoLuot.error = null
    }
    private fun chonThe_2213(ma: String) {
        maDangChon_2213 = ma
        val the = danhSach.firstOrNull { it.maThe_2213 == ma } ?: return
        txtDangChon.text = "Đang chọn: ${the.maThe_2213}" +
                " · ${the.hoTen_2213} · ${the.soLuot_2213} lượt"
        hienChiTiet_2213(the)
    }
    private fun hienChiTiet_2213(the: TheLuot) {
        val noiDung = "Mã thẻ: ${the.maThe_2213}\n" +
                "Họ tên: ${the.hoTen_2213}\n" +
                "Lượt gốc: ${the.soLuot_2213}\n" +
                "Tên viết tắt: ${the.tenVietTat_2213}\n" +
                "Nhóm: ${the.nhomLuot_2213}"
        AlertDialog.Builder(this)
            .setTitle("Chi tiết thẻ")
            .setMessage(noiDung)
            .setPositiveButton("Đóng", null)
            .show()
    }
    private fun capNhatTong_2213() {
        val tongCo = danhSach.sumOf { it.hienCo_2213 }
        val tongGd = danhSach.sumOf { it.soGiaoDichDi_2213 }
        txtTong.text = "Tổng lượt hiện có: $tongCo · " +
                "Tổng giao dịch đi: $tongGd"
    }
    private fun hienDangChon_2213() {
        val the = danhSach.firstOrNull {
            it.maThe_2213 == maDangChon_2213
        } ?: return
        txtDangChon.text = "Đang chọn: ${the.maThe_2213} · " +
                "${the.hoTen_2213} · Gốc ${the.soLuot_2213} · " +
                "Có ${the.hienCo_2213} · Giảm ${the.daGiam_2213} · " +
                "Nhận ${the.daNhan_2213} · Ghi chú: ${the.ghiChu_2213}"
    }

    private fun chuyenLuot_2213() {
        val nguon = danhSach.firstOrNull {
            it.maThe_2213 == maDangChon_2213
        }
        val maDich = edtMaDich.text.toString().chuanHoaTen_2213()
        val dich = danhSach.firstOrNull { it.maThe_2213 == maDich }
        val q = edtSoXuLy.text.toString().trim().toIntOrNull() ?: 0
        val ghiChu = edtGhiChu.text.toString().chuanHoaTen_2213()
        if (nguon == null || dich == null) return
        nguon.hienCo_2213 -= q + 1
        nguon.daGiam_2213 += q + 1
        nguon.soGiaoDichDi_2213++
        dich.hienCo_2213 += q
        dich.daNhan_2213 += q
        nguon.ghiChu_2213 = ghiChu
        dich.ghiChu_2213 = ghiChu
        adapter.notifyDataSetChanged()
        hienDangChon_2213()
        capNhatTong_2213()
        edtSoXuLy.text.clear()
        edtGhiChu.text.clear()
        edtMaDich.error = null
        edtSoXuLy.error = null
        edtGhiChu.error = null
    }
}
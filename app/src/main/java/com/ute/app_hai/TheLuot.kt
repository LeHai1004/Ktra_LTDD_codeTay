package com.ute.app_hai

data class TheLuot(
    val maThe_2213: String,
    val hoTen_2213: String,
    val soLuot_2213: Int,
    val tenVietTat_2213: String,
    val nhomLuot_2213: String,
    var hienCo_2213: Int = soLuot_2213,
    var daGiam_2213: Int = 0,
    var daNhan_2213: Int = 0,
    var soGiaoDichDi_2213: Int = 0,
    var ghiChu_2213: String = ""
)

fun String.chuanHoaTen_2213(): String {
    return this.trim()
}

fun String.vietTatTen_2213(): String {
    return this.trim()
        .split(Regex("\\s+"))
        .filter { it.isNotEmpty() }
        .joinToString("") {
            it.first().uppercaseChar().toString()
        }
}

object QuyTacThe_2213 {
    fun taoMaThe_2213(soThuTu: Int): String =
        "T$soThuTu"

    fun phanLoai_2213(soLuong: Int): String =
        when (soLuong) {
            in 1..3 -> "Ít lượt"
            in 4..6 -> "Vừa lượt"
            in 7..9 -> "Nhiều lượt"
            else -> "Không hợp lệ"
        }
}
package com.example.khovattu

object QuyTacVatTu_2346 {
    fun taoMaVatTu_2346(soThuTu: Int): String = "VT$soThuTu"

    fun phanLoai_2346(soLuong: Int): String = when (soLuong) {
        in 1..3 -> "Tồn ít"
        in 4..6 -> "Tồn vừa"
        in 7..9 -> "Tồn nhiều"
        else -> "Không hợp lệ"
    }
}
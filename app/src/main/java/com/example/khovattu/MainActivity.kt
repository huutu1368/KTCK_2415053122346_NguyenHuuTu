package com.example.khovattu

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.khovattu.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: VatTuAdapter
    private val danhSach = mutableListOf<VatTu>()
    private var soThuTu = 0
    private var maDangChon: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        adapter = VatTuAdapter(danhSach, ::chonVatTu)
        binding.rvVatTu.layoutManager = LinearLayoutManager(this)
        binding.rvVatTu.adapter = adapter
        binding.btnThem.setOnClickListener { themVatTu_2346() }
    }
    fun themVatTu_2346() {
        fun themVatTu_2346() {
            val ten = binding.edtTenVatTu.text.toString().chuanHoaTen_2346()
            val tonDau = binding.edtTonDau.text.toString().trim().toIntOrNull()
            binding.edtTenVatTu.error =
                if (ten.length in 2..40) null else "Tên phải có 2–40 ký tự"
            binding.edtTonDau.error =
                if (tonDau != null && tonDau in 1..9) null else "Nhập số nguyên từ 1 đến 9"
            if (ten.length !in 2..40 || tonDau == null || tonDau !in 1..9) return
            soThuTu++
            val vatTu = VatTu(
                maVatTu_2346 = QuyTacVatTu_2346.taoMaVatTu_2346(soThuTu),
                tenVatTu_2346 = ten,
                tonDau_2346 = tonDau,
                tenVietTat_2346 = ten.vietTatTen_2346(),
                nhomTonDau_2346 = QuyTacVatTu_2346.phanLoai_2346(tonDau)
            )
            danhSach.add(vatTu)
            adapter.notifyItemInserted(danhSach.lastIndex)
            binding.edtTenVatTu.text.clear()
            binding.edtTonDau.text.clear()
            binding.edtTenVatTu.error = null
            binding.edtTonDau.error = null
        }
    }
    private fun chonVatTu(maVatTu: String) {
        val vatTu = danhSach.find { it.maVatTu_2346 == maVatTu } ?: return
        maDangChon = maVatTu
        binding.txtDangChon.text =
            "Đang chọn: ${vatTu.maVatTu_2346} · ${vatTu.tenVatTu_2346} · Tồn đầu ${vatTu.tonDau_2346}"
        AlertDialog.Builder(this)
            .setTitle("Chi tiết vật tư")
            .setMessage(
                "Mã: ${vatTu.maVatTu_2346}\n" +
                        "Tên: ${vatTu.tenVatTu_2346}\n" +
                        "Tồn đầu: ${vatTu.tonDau_2346}\n" +
                        "Tên viết tắt: ${vatTu.tenVietTat_2346}\n" +
                        "Nhóm: ${vatTu.nhomTonDau_2346}"
            )
            .setPositiveButton("Đóng", null)
            .show()
    }
}
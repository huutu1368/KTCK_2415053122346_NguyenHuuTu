package com.example.khovattu
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.khovattu.databinding.ItemVatTuBinding
class VatTuAdapter(
    private val danhSach: List<VatTu>,
    private val khiChon: (String) -> Unit
) : RecyclerView.Adapter<VatTuAdapter.VatTuViewHolder>() {
    class VatTuViewHolder(val txtVatTu: TextView) :
        RecyclerView.ViewHolder(txtVatTu)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VatTuViewHolder {
        val binding = ItemVatTuBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VatTuViewHolder(binding.root)
    }
    override fun getItemCount(): Int = danhSach.size
    override fun onBindViewHolder(holder: VatTuViewHolder, position: Int) {
        val vatTu = danhSach[position]
        holder.txtVatTu.text =
            "${vatTu.maVatTu_2346} · ${vatTu.tenVatTu_2346} · Tồn đầu ${vatTu.tonDau_2346}\n" +
                    "${vatTu.tenVietTat_2346} · ${vatTu.nhomTonDau_2346}"
        holder.txtVatTu.setOnClickListener {
            khiChon(vatTu.maVatTu_2346)
        }
    }
}
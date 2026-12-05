package com.ute.app_hai
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
class TheLuotAdapter(
    private val ds: List<TheLuot>,
    private val onChon: (String) -> Unit,


) : RecyclerView.Adapter<TheLuotAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val ma: TextView = v.findViewById(R.id.txtMaThe)
        val ten: TextView = v.findViewById(R.id.txtHoTen)
        val luot: TextView = v.findViewById(R.id.txtSoLuot)
        val chiTiet: TextView = v.findViewById(R.id.txtChiTiet)
    }
    override fun onCreateViewHolder(p: ViewGroup, t: Int): VH {
        val v = LayoutInflater.from(p.context)
            .inflate(R.layout.item_the, p, false)
        return VH(v)
    }
    override fun getItemCount() = ds.size
    override fun onBindViewHolder(h: VH, i: Int) {
        val the = ds[i]
        h.ma.text = the.maThe_2213
        h.ten.text = the.hoTen_2213
        h.luot.text = "${the.soLuot_2213} lượt"
        h.chiTiet.text = "Có ${the.hienCo_2213} · " +
                "Giảm ${the.daGiam_2213} · Nhận ${the.daNhan_2213}\n" +
                "Ghi chú: ${the.ghiChu_2213}"
        h.itemView.setOnClickListener {
            onChon(the.maThe_2213)
        }
    }
}
package FelixVal05.dompetku_v3

import FelixVal05.dompetku_v3.databinding.ItemKategoriBinding
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class adapterKategori(private val listKategori: ArrayList<dcKategori>): RecyclerView.Adapter<adapterKategori.ListViewHolder>() {

    private lateinit var onItemClickCallback: OnItemClickCallBack
    interface OnItemClickCallBack{
        fun onItemClicked(pos: Int)
        fun delData(pos: Int)
    }
    fun setOnItemClickCallBack(onItemClickCallBack: OnItemClickCallBack){
        this.onItemClickCallback = onItemClickCallBack
    }

    class ListViewHolder(val binding: ItemKategoriBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val binding = ItemKategoriBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ListViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return listKategori.size
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val kategori = listKategori[position]
        holder.binding.tvNamaKategori.text = kategori.nama
        holder.binding.tvJenisKategori.text = kategori.jenis

        holder.binding.btnHapus.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION && ::onItemClickCallback.isInitialized){
                onItemClickCallback.delData(pos)
            }
        }

        holder.itemView.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION && ::onItemClickCallback.isInitialized){
                onItemClickCallback.onItemClicked(pos)
            }
        }
    }
}
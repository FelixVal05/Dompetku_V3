package FelixVal05.dompetku_v3

import FelixVal05.dompetku_v3.databinding.ActivityTransaksiBinding
import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class TransaksiActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTransaksiBinding
    lateinit var sp: SharedPreferences

    private var _arPemasukan = ArrayList<dcTransaksi>()
    private var _arPengeluaran = ArrayList<dcTransaksi>()
    private val _arTampil = ArrayList<dcTransaksi>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityTransaksiBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        sp = getSharedPreferences("data_sp", MODE_PRIVATE)

        binding.btnTerapkan.setOnClickListener {
            prosesData()
        }
    }

    override fun onResume() {
        super.onResume()
        loadData()
        prosesData()
    }

    private fun ambilData(key: String): ArrayList<dcTransaksi> {
        val gson = Gson()
        val isiSP = sp.getString(key, null)
        val type = object : TypeToken<ArrayList<dcTransaksi>>() {}.type
        var hasil = ArrayList<dcTransaksi>()
        if (isiSP != null) {
            hasil = gson.fromJson(isiSP, type)
        }
        return hasil
    }

    private fun loadData() {
        _arPemasukan = ambilData("spPemasukan")
        for (t in _arPemasukan) {
            t.jenis = "Pemasukan"
        }

        _arPengeluaran = ambilData("spPengeluaran")
        for (t in _arPengeluaran) {
            t.jenis = "Pengeluaran"
        }
    }

    private fun prosesData() {
        _arTampil.clear()
        if (binding.rbSemua.isChecked){
            _arTampil.addAll(_arPemasukan)
            _arTampil.addAll(_arPengeluaran)
        }
        else if (binding.rbFilterPemasukan.isChecked) {
            _arTampil.addAll(_arPemasukan)
        }
        else {
            _arTampil.addAll(_arPengeluaran)
        }

        val cari = binding.etCari.text.toString().lowercase()
        if (cari.isNotEmpty()){
            val hasilCari = ArrayList<dcTransaksi>()
            for (t in _arTampil){
                if (t.kategori.lowercase().contains(cari) || t.keterangan.lowercase().contains(cari)){
                    hasilCari.add(t)
                }
            }
            _arTampil.clear()
            _arTampil.addAll(hasilCari)
        }

        binding.tvInfo.text = "Menampilkan ${_arTampil.size} transaksi"
        tampilkanData()
    }

    private fun tampilkanData() {
        binding.rvSemuaTransaksi.layoutManager = LinearLayoutManager(this)
        val adapterTrx = adapterTransaksi(_arTampil)
        binding.rvSemuaTransaksi.adapter = adapterTrx
    }

}
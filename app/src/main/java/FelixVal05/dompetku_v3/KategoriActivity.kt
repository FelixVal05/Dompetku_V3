package FelixVal05.dompetku_v3

import FelixVal05.dompetku_v3.databinding.ActivityKategoriBinding
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager

class KategoriActivity : AppCompatActivity() {
    private lateinit var binding: ActivityKategoriBinding
    private var _arKategori = ArrayList<dcKategori>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityKategoriBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        _arKategori.add(dcKategori("Gaji","Pemasukan"))
        _arKategori.add(dcKategori("Makan", "Pengeluaran"))
        _arKategori.add(dcKategori("Transport", "Pengeluaran"))

        tampilkanData()
    }

    private fun tampilkanData(){
        binding.rvKategori.layoutManager = LinearLayoutManager(this)
        val adapterKat = adapterKategori(_arKategori)
        binding.rvKategori.adapter = adapterKat
    }
}
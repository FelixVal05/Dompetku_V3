package FelixVal05.dompetku_v3

import FelixVal05.dompetku_v3.databinding.ActivityKategoriBinding
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class KategoriActivity : AppCompatActivity() {
    private lateinit var binding: ActivityKategoriBinding
    private var _arKategori = ArrayList<dcKategori>()
    lateinit var sp: SharedPreferences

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

        sp = getSharedPreferences("data_sp",MODE_PRIVATE)

        val gson = Gson()
        val isiSP = sp.getString("spKategori",null)
        val type = object  : TypeToken<ArrayList<dcKategori>>() {}.type
        if (isiSP != null){
            _arKategori = gson.fromJson(isiSP,type)
        }
        tampilkanData()

        binding.btnSimpanKategori.setOnClickListener {
            val nama = binding.etNamaKategori.text.toString()
            var jenis = "Pemasukan"
            if (binding.rbPengeluaran.isChecked){
                jenis = "Pengeluaran"
            }

            if (nama.isEmpty()){
                Toast.makeText(this,"Nama Kategori harus diisi", Toast.LENGTH_SHORT).show()
            }
            else{
                _arKategori.add(dcKategori(nama,jenis))
                Toast.makeText(this,"$nama berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                simpanKeSP()
                tampilkanData()
                resetForm()
            }
        }

    }

    private fun tampilkanData(){
        binding.rvKategori.layoutManager = LinearLayoutManager(this)
        val adapterKat = adapterKategori(_arKategori)
        binding.rvKategori.adapter = adapterKat
    }

    private fun resetForm(){
        binding.etNamaKategori.setText("")
        binding.rbPemasukan.isChecked = true
    }

    private fun simpanKeSP(){
        val gson = Gson()
        val json = gson.toJson(_arKategori)
        sp.edit {
            putString("spKategori",json)
        }
    }
}
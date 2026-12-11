package FelixVal05.dompetku_v3

import FelixVal05.dompetku_v3.databinding.ActivityCatatBinding
import android.app.DatePickerDialog
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.Calendar
import java.util.TimeZone

class CatatActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCatatBinding
    private var _arTransaksi = ArrayList<dcTransaksi>()
    private var jenis = "Pemasukan"

    lateinit var sp: SharedPreferences
    private var _arKategori = ArrayList<dcKategori>()
    private var listKategori = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityCatatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val dataJenis = intent.getStringExtra("jenis")
        if (dataJenis != null){
            jenis = dataJenis
        }

        binding.tvJudulCatat.text = "Catat $jenis"

        sp = getSharedPreferences("data_sp",MODE_PRIVATE)
        val gson = Gson()
        val isiSP = sp.getString("spKategori",null)
        val type = object : TypeToken<ArrayList<dcKategori>>() {}.type
        if (isiSP != null) {
            _arKategori = gson.fromJson(isiSP,type)
            for (k in _arKategori){
                if (k.jenis == jenis){
                    listKategori.add(k.nama)
                }
            }
        }

        val adapterSpinner = ArrayAdapter(this,android.R.layout.simple_spinner_dropdown_item, listKategori)
        binding.spKategori.adapter = adapterSpinner

        if (listKategori.isEmpty()){
            Toast.makeText(this, "Belum ada kategori $jenis, tambahkan dulu di menu Kategori", Toast.LENGTH_LONG).show()
        }

        binding.etTanggal.setOnClickListener {
            pilihTanggal()
        }

        _arTransaksi.add(dcTransaksi("1/12/2026", "Gaji", 3000000, "Gaji bulanan"))
        _arTransaksi.add(dcTransaksi("5/12/2026", "Makan", 25000, "Nasi goreng"))

        tampilkanData()
    }

    private fun tampilkanData(){
        binding.rvTransaksi.layoutManager = LinearLayoutManager(this)
        val adapterTrans = adapterTransaksi(_arTransaksi)
        binding.rvTransaksi.adapter = adapterTrans
    }

    private fun pilihTanggal(){
        val calendar = Calendar.getInstance(TimeZone.getTimeZone("Asia/Jakarta"))
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(this, {_, selectedYear, selectedMonth, selectedDay ->
            binding.etTanggal.setText("$selectedDay/${selectedMonth+1}/$selectedYear")
        },year, month,day)
        datePickerDialog.show()
    }
}
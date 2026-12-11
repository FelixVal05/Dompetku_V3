package FelixVal05.dompetku_v3

import FelixVal05.dompetku_v3.databinding.ActivityLaporanBinding
import java.util.Calendar
import java.util.TimeZone
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LaporanActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLaporanBinding

    private val _listBulan = arrayListOf(
        "Januari", "Februari", "Maret", "April", "Mei", "Juni",
        "Juli", "Agustus", "September", "Oktober", "November", "Desember"
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLaporanBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val adapterBulan = ArrayAdapter(this,android.R.layout.simple_spinner_dropdown_item, _listBulan)
        binding.spBulan.adapter = adapterBulan

        val calendar = Calendar.getInstance(TimeZone.getTimeZone("Asia/Jakarta"))
        binding.spBulan.setSelection(calendar.get(Calendar.MONTH))
        binding.etTahun.setText(calendar.get(Calendar.YEAR).toString())

        tampilkanPeriode()

        binding.btnTampilkan.setOnClickListener {
            tampilkanPeriode()
        }
    }

    private fun tampilkanPeriode(){
        val tahunText = binding.etTahun.text.toString()
        if (tahunText.isEmpty()){
            Toast.makeText(this,"Tahun harus diisi", Toast.LENGTH_SHORT).show()
        }
        else {
            val bulan = binding.spBulan.selectedItemPosition + 1
            val tahun = tahunText.toInt()

            binding.tvPeriode.text = "Periode : ${_listBulan[bulan-1]} $tahun (bulan ke-$bulan)"
        }
    }
}
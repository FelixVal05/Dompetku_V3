package FelixVal05.dompetku_v3

import FelixVal05.dompetku_v3.databinding.ActivityCatatBinding
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager

class CatatActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCatatBinding
    private var _arTransaksi = ArrayList<dcTransaksi>()

    private var jenis = "Pemasukan"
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

        _arTransaksi.add(dcTransaksi("1/12/2026", "Gaji", 3000000, "Gaji bulanan"))
        _arTransaksi.add(dcTransaksi("5/12/2026", "Makan", 25000, "Nasi goreng"))

        tampilkanData()
    }

    private fun tampilkanData(){
        binding.rvTransaksi.layoutManager = LinearLayoutManager(this)
        val adapterTrans = adapterTransaksi(_arTransaksi)
        binding.rvTransaksi.adapter = adapterTrans
    }
}
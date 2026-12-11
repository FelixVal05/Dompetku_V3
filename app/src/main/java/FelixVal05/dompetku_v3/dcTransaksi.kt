package FelixVal05.dompetku_v3

data class dcTransaksi(
    var tanggal: String,
    var kategori: String,
    var jumlah: Int,
    var keterangan: String,
    var jenis: String = ""
)

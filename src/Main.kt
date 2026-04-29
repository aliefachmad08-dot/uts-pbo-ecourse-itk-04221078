class Peserta(val nama: String)

class KelasKursus(
    val namaKelas: String,
    private val kapasitasMax: Int
) {
    private val daftarSiswa = mutableListOf<Peserta>()

    fun tambahPeserta(peserta: Peserta) {
        if (daftarSiswa.size >= kapasitasMax) {
            println("❌ Kelas penuh!")
        } else {
            daftarSiswa.add(peserta)
            println("✅ ${peserta.nama} berhasil daftar")
        }
    }
}

fun main() {
    val kelas = KelasKursus("Kotlin", 2)

    val p1 = Peserta("Alief")
    val p2 = Peserta("Budi")
    val p3 = Peserta("Citra")

    kelas.tambahPeserta(p1)
    kelas.tambahPeserta(p2)
    kelas.tambahPeserta(p3)
}
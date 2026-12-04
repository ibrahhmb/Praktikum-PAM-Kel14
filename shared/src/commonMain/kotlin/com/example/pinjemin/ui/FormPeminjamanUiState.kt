package com.example.pinjemin.ui

/**
 * Representasi state UI untuk layar form tambah peminjaman buku.
 */
data class FormPeminjamanUiState(
    val namaPeminjam: String = "",
    val judulBuku: String = "",
    val penulisBuku: String = "",
    val isbnBuku: String = "",
    val kategoriBuku: String = "",
    val tanggalPinjam: String = "2026-12-04",
    val catatan: String = "",
    val sedangMenyimpan: Boolean = false,
    val pesan: String? = null,
    val labelFoto: String? = null,
    val izinKameraDitolak: Boolean = false
) {
    /**
     * Dihitung dari kondisi input wajib sehingga tombol simpan hanya aktif saat valid.
     */
    val bisaSimpan: Boolean
        get() = namaPeminjam.isNotBlank() &&
            judulBuku.isNotBlank() &&
            penulisBuku.isNotBlank() &&
            tanggalPinjam.isNotBlank() &&
            !sedangMenyimpan
}

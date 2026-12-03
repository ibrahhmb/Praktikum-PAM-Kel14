package com.example.pinjemin.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pinjemin.model.StatusPeminjaman

private data class GayaStatus(
    val teks: String,
    val warnaLatar: Color,
    val warnaTeks: Color
)

/**
 * Komponen pill label status untuk menampilkan [StatusPeminjaman].
 */
@Composable
fun LabelStatus(
    status: StatusPeminjaman,
    modifier: Modifier = Modifier
) {
    val gaya = when (status) {
        is StatusPeminjaman.Diajukan -> GayaStatus(
            teks = "Diajukan",
            warnaLatar = Color(0xFFFEF3C7),
            warnaTeks = Color(0xFFB45309)
        )

        is StatusPeminjaman.Disetujui -> GayaStatus(
            teks = "Disetujui",
            warnaLatar = Color(0xFFD1FAE5),
            warnaTeks = Color(0xFF047857)
        )

        is StatusPeminjaman.Ditolak -> GayaStatus(
            teks = "Ditolak",
            warnaLatar = Color(0xFFFEE2E2),
            warnaTeks = Color(0xFFB91C1C)
        )
    }

    Text(
        text = gaya.teks,
        modifier = modifier
            .background(
                color = gaya.warnaLatar,
                shape = RoundedCornerShape(50)
            )
            .padding(horizontal = 12.dp, vertical = 5.dp),
        style = MaterialTheme.typography.labelMedium.copy(
            fontWeight = FontWeight.SemiBold,
            color = gaya.warnaTeks
        )
    )
}

@Preview
@Composable
private fun LabelStatusPreview() {
    MaterialTheme {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            LabelStatus(StatusPeminjaman.Diajukan)
            LabelStatus(StatusPeminjaman.Disetujui("7 Hari", "Ibu Sari"))
            LabelStatus(StatusPeminjaman.Ditolak("Stok habis"))
        }
    }
}

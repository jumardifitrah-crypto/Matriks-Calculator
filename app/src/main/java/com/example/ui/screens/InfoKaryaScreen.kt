package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.OfflineBolt
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.IndigoContainer
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.OnAmberContainer
import com.example.ui.theme.OnEmeraldContainer
import com.example.ui.theme.OnIndigoContainer

@Composable
fun InfoKaryaScreen(modifier: Modifier = Modifier) {
  Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 680.dp).fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      // Developer & Program Identity Card
      item {
        Card(
          shape = MaterialTheme.shapes.large,
          colors = CardDefaults.cardColors(containerColor = IndigoPrimary),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Image(
                painter = painterResource(id = R.drawable.ic_matrix_logo),
                contentDescription = "Logo Matriks Calculator",
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(60.dp).clip(RoundedCornerShape(14.dp)),
              )
              Spacer(modifier = Modifier.width(14.dp))
              Column {
                Text(
                  text = "Matriks Calculator",
                  style = MaterialTheme.typography.headlineSmall,
                  fontWeight = FontWeight.Bold,
                  color = Color.White,
                )
                Text(
                  text = "Matematika Tingkat Lanjut • Kelas XI (Fase F)",
                  style = MaterialTheme.typography.bodySmall,
                  color = Color.White.copy(alpha = 0.85f),
                )
              }
            }

            Surface(
              color = EmeraldContainer,
              shape = RoundedCornerShape(10.dp),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Icon(
                  imageVector = Icons.Rounded.OfflineBolt,
                  contentDescription = null,
                  tint = EmeraldSuccess,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = "Berjalan 100% Offline Tanpa Koneksi Internet",
                  style = MaterialTheme.typography.labelMedium,
                  fontWeight = FontWeight.Bold,
                  color = OnEmeraldContainer,
                )
              }
            }
          }
        }
      }

      // Karya Digital Details
      item {
        Card(
          shape = MaterialTheme.shapes.large,
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Text(
              text = "Identitas Karya",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary,
            )

            InfoDetailRow(
              icon = Icons.Rounded.Person,
              label = "Pengembang",
              value = "Jumardi, S.Pd.",
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            InfoDetailRow(
              icon = Icons.Rounded.WorkspacePremium,
              label = "Program",
              value = "10.000 Karya Digital Guru Tahun 2026 – Dinas Pendidikan Provinsi Sulawesi Selatan",
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            InfoDetailRow(
              icon = Icons.Rounded.School,
              label = "Sasaran Pembelajaran",
              value = "Murid SMA Kelas XI (Fase F) – Matematika Tingkat Lanjut",
            )
          }
        }
      }

      // Panduan Singkat Penggunaan Aplikasi
      item {
        Card(
          shape = MaterialTheme.shapes.large,
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Text(
              text = "Panduan Singkat Penggunaan",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary,
            )

            GuideStepItem(
              icon = Icons.Rounded.MenuBook,
              badgeColor = IndigoContainer,
              badgeTint = OnIndigoContainer,
              title = "1. Tab Beranda (Konsep Dasar)",
              description =
                "Pahami konsep ordo dan ketuk angka pada contoh matriks untuk melihat posisi baris dan kolom (aᵢⱼ), serta pelajari syarat penjumlahan, pengurangan, dan perkalian matriks.",
            )

            GuideStepItem(
              icon = Icons.Rounded.Calculate,
              badgeColor = AmberContainer,
              badgeTint = OnAmberContainer,
              title = "2. Tab Kalkulator Matriks Pintar",
              description =
                "Pilih ordo Matriks A dan B (1×1 hingga 4×4), isi bilangan bulat positif, negatif, atau nol (gunakan tombol 'Isi Acak' atau '± Tanda' untuk cepat), lalu pilih operasi (+, -, ×). Ketuk elemen hasil untuk melihat langkah baris × kolomnya!",
            )

            GuideStepItem(
              icon = Icons.Rounded.Quiz,
              badgeColor = EmeraldContainer,
              badgeTint = OnEmeraldContainer,
              title = "3. Tab Kuis Evaluasi",
              description =
                "Kerjakan 10 soal latihan mandiri (pilihan ganda, isian singkat, dan soal cerita numerasi). Raih skor minimal 75 untuk memperoleh lencana 'Kompeten' serta pelajari pembahasan lengkapnya.",
            )
          }
        }
      }

      item { Spacer(modifier = Modifier.height(12.dp)) }
    }
  }
}

@Composable
private fun InfoDetailRow(
  icon: ImageVector,
  label: String,
  value: String,
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.Top,
  ) {
    Surface(
      color = IndigoContainer,
      shape = RoundedCornerShape(10.dp),
      modifier = Modifier.size(38.dp),
    ) {
      Box(contentAlignment = Alignment.Center) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = OnIndigoContainer,
          modifier = Modifier.size(20.dp),
        )
      }
    }
    Spacer(modifier = Modifier.width(12.dp))
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = label,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      Text(
        text = value,
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onSurface,
      )
    }
  }
}

@Composable
private fun GuideStepItem(
  icon: ImageVector,
  badgeColor: Color,
  badgeTint: Color,
  title: String,
  description: String,
) {
  Surface(
    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
    shape = RoundedCornerShape(12.dp),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Row(
      modifier = Modifier.padding(12.dp),
      verticalAlignment = Alignment.Top,
    ) {
      Surface(
        color = badgeColor,
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.size(36.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = icon,
            contentDescription = null,
            tint = badgeTint,
            modifier = Modifier.size(20.dp),
          )
        }
      }
      Spacer(modifier = Modifier.width(12.dp))
      Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(2.dp),
      ) {
        Text(
          text = title,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
        )
        Text(
          text = description,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
  }
}

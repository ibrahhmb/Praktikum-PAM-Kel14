package com.example.pinjemin.platform

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

private var appContextRef: Context? = null

@Composable
actual fun rememberAmbilFoto(onHasil: (HasilFoto) -> Unit): PeluncurFoto {
    val context = LocalContext.current
    appContextRef = context.applicationContext

    val kameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            onHasil(HasilFoto.Berhasil("Foto buku (${bitmap.width}x${bitmap.height})"))
        } else {
            onHasil(HasilFoto.Dibatalkan)
        }
    }

    val izinLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { diizinkan ->
        if (diizinkan) {
            kameraLauncher.launch(null)
        } else {
            onHasil(HasilFoto.Ditolak)
        }
    }

    return remember(context) {
        object : PeluncurFoto {
            override fun luncurkan() {
                val sudahIzin = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.CAMERA
                ) == PackageManager.PERMISSION_GRANTED

                if (sudahIzin) {
                    kameraLauncher.launch(null)
                } else {
                    izinLauncher.launch(Manifest.permission.CAMERA)
                }
            }
        }
    }
}

actual fun bukaPengaturanAplikasi() {
    val ctx = appContextRef ?: return
    val intent = Intent(
        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.fromParts("package", ctx.packageName, null)
    ).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }
    ctx.startActivity(intent)
}

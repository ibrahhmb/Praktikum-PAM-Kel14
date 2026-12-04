package com.example.pinjemin.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import platform.AVFoundation.AVAuthorizationStatusAuthorized
import platform.AVFoundation.AVAuthorizationStatusNotDetermined
import platform.AVFoundation.AVCaptureDevice
import platform.AVFoundation.AVMediaTypeVideo
import platform.AVFoundation.authorizationStatusForMediaType
import platform.AVFoundation.requestAccessForMediaType
import platform.Foundation.NSURL
import platform.UIKit.UIApplication
import platform.UIKit.UIApplicationOpenSettingsURLString

@Composable
actual fun rememberAmbilFoto(onHasil: (HasilFoto) -> Unit): PeluncurFoto {
    return remember {
        object : PeluncurFoto {
            override fun luncurkan() {
                when (AVCaptureDevice.authorizationStatusForMediaType(AVMediaTypeVideo)) {
                    AVAuthorizationStatusAuthorized -> {
                        onHasil(HasilFoto.Berhasil("Foto buku (iOS Kamera)"))
                    }
                    AVAuthorizationStatusNotDetermined -> {
                        AVCaptureDevice.requestAccessForMediaType(AVMediaTypeVideo) { diizinkan ->
                            if (diizinkan) {
                                onHasil(HasilFoto.Berhasil("Foto buku (iOS Kamera)"))
                            } else {
                                onHasil(HasilFoto.Ditolak)
                            }
                        }
                    }
                    else -> {
                        onHasil(HasilFoto.Ditolak)
                    }
                }
            }
        }
    }
}

actual fun bukaPengaturanAplikasi() {
    val url = NSURL.URLWithString(UIApplicationOpenSettingsURLString) ?: return
    UIApplication.sharedApplication.openURL(url)
}

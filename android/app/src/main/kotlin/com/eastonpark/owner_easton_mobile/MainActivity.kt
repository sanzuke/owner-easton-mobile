package com.eastonpark.owner_easton_mobile

import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import android.os.Bundle
import io.flutter.embedding.android.FlutterFragmentActivity

// local_auth (prompt biometrik) di Android membutuhkan FragmentActivity.
class MainActivity : FlutterFragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        buatChannelNotifikasi()
    }

    // Push FCM yang tidak menyebut channel jatuh ke channel bawaan "Miscellaneous" (importance default:
    // masuk bar notifikasi tanpa popup). Channel ini ber-importance HIGH supaya tampil sebagai
    // heads-up; id-nya dirujuk meta-data default_notification_channel_id di AndroidManifest.
    private fun buatChannelNotifikasi() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val channel = NotificationChannel(
            "bms_notifikasi_penting",
            "Notifikasi Easton Park",
            NotificationManager.IMPORTANCE_HIGH,
        ).apply { description = "Tagihan, pengumuman, dan informasi unit Anda" }
        getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
    }
}

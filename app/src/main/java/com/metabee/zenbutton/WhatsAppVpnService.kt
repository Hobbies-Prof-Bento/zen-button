package com.metabee.zenbutton

import android.app.AlarmManager
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.net.VpnService
import android.os.Build
import android.os.ParcelFileDescriptor
import android.os.PowerManager
import android.os.SystemClock
import android.util.Log
import androidx.core.app.NotificationCompat

class WhatsAppVpnService : VpnService() {

    companion object {
        const val WHATSAPP_PACKAGE = "com.whatsapp"
        const val WHATSAPP_BUSINESS_PACKAGE = "com.whatsapp.w4b"
        private const val CHANNEL_ID = "zen_button_vpn"
        private const val NOTIFICATION_ID = 1
        const val ACTION_UNBLOCK = "com.metabee.zenbutton.UNBLOCK"
        const val ACTION_KEEPALIVE = "com.metabee.zenbutton.KEEPALIVE"
        private const val TAG = "ZenButtonVPN"
        private const val KEEPALIVE_INTERVAL_MS = 10 * 60 * 1000L // 10 minutos

        var isRunning = false
            private set

        fun start(context: Context) {
            val intent = Intent(context, WhatsAppVpnService::class.java)
            intent.action = "START"
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
            scheduleKeepAlive(context)
        }

        fun stop(context: Context) {
            cancelKeepAlive(context)
            val intent = Intent(context, WhatsAppVpnService::class.java)
            intent.action = "STOP"
            context.startService(intent)
        }

        private fun getKeepAlivePendingIntent(context: Context): PendingIntent {
            val intent = Intent(context, KeepAliveReceiver::class.java)
            return PendingIntent.getBroadcast(
                context, 99, intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        }

        fun scheduleKeepAlive(context: Context) {
            val am = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            val pi = getKeepAlivePendingIntent(context)
            am.setRepeating(
                AlarmManager.ELAPSED_REALTIME_WAKEUP,
                SystemClock.elapsedRealtime() + KEEPALIVE_INTERVAL_MS,
                KEEPALIVE_INTERVAL_MS,
                pi
            )
            Log.d(TAG, "KeepAlive agendado a cada ${KEEPALIVE_INTERVAL_MS / 60000} min")
        }

        private fun cancelKeepAlive(context: Context) {
            val am = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            am.cancel(getKeepAlivePendingIntent(context))
            Log.d(TAG, "KeepAlive cancelado")
        }
    }

    private var vpnInterface: ParcelFileDescriptor? = null
    private var wakeLock: PowerManager.WakeLock? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            "STOP" -> {
                stopVpn()
                stopSelf()
            }
            else -> {
                acquireWakeLock()
                rebuildVpn()
            }
        }
        return START_STICKY
    }

    private fun acquireWakeLock() {
        if (wakeLock == null) {
            val pm = getSystemService(Context.POWER_SERVICE) as PowerManager
            wakeLock = pm.newWakeLock(
                PowerManager.PARTIAL_WAKE_LOCK,
                "ZenButton::VpnWakeLock"
            ).apply {
                acquire(24 * 60 * 60 * 1000L) // max 24h, renovado a cada rebuild
            }
            Log.d(TAG, "WakeLock adquirido")
        }
    }

    private fun releaseWakeLock() {
        wakeLock?.let {
            if (it.isHeld) it.release()
            Log.d(TAG, "WakeLock liberado")
        }
        wakeLock = null
    }

    private fun rebuildVpn() {
        try {
            vpnInterface?.close()
        } catch (_: Exception) {}
        vpnInterface = null

        val waBlocked = WhatsAppBlocker.isWhatsAppBlocked(this)
        val bizBlocked = WhatsAppBlocker.isBusinessBlocked(this)

        if (!waBlocked && !bizBlocked) {
            stopVpn()
            stopSelf()
            return
        }

        createNotificationChannel()
        startForeground(NOTIFICATION_ID, buildNotification(waBlocked, bizBlocked))

        try {
            val builder = Builder()
                .setSession("Zen Button")
                .addAddress("10.0.0.2", 32)
                .addRoute("0.0.0.0", 0)

            if (waBlocked) {
                try { builder.addAllowedApplication(WHATSAPP_PACKAGE) } catch (_: Exception) {}
            }
            if (bizBlocked) {
                try { builder.addAllowedApplication(WHATSAPP_BUSINESS_PACKAGE) } catch (_: Exception) {}
            }

            vpnInterface = builder.establish()
            isRunning = true
        } catch (e: Exception) {
            stopSelf()
        }
    }

    private fun stopVpn() {
        try {
            vpnInterface?.close()
        } catch (_: Exception) {}
        vpnInterface = null
        isRunning = false
        releaseWakeLock()
        @Suppress("DEPRECATION")
        stopForeground(true)
    }

    override fun onDestroy() {
        Log.d(TAG, "onDestroy chamado")
        val shouldBeBlocked = WhatsAppBlocker.isAnyBlocked(this)
        stopVpn()
        super.onDestroy()
        // Se ainda deveria estar bloqueado, o sistema matou o serviço — reagendar
        if (shouldBeBlocked) {
            Log.d(TAG, "Serviço morto pelo sistema, reagendando restart")
            scheduleKeepAlive(this)
        }
    }

    override fun onRevoke() {
        Log.d(TAG, "onRevoke - usuário revogou a VPN")
        WhatsAppBlocker.unblockAll(this)
        stopVpn()
        super.onRevoke()
    }

    override fun onTaskRemoved(rootIntent: Intent?) {
        Log.d(TAG, "onTaskRemoved - app removido dos recentes")
        if (WhatsAppBlocker.isAnyBlocked(this)) {
            scheduleKeepAlive(this)
        }
        super.onTaskRemoved(rootIntent)
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Zen Button",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Indica quando o WhatsApp está sem internet"
                setShowBadge(false)
            }
            val nm = getSystemService(NotificationManager::class.java)
            nm.createNotificationChannel(channel)
        }
    }

    private fun buildNotification(waBlocked: Boolean, bizBlocked: Boolean): Notification {
        val unblockIntent = Intent(ACTION_UNBLOCK).setPackage(packageName)
        val unblockPending = PendingIntent.getBroadcast(
            this, 0, unblockIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val title = when {
            waBlocked && bizBlocked -> "WhatsApp + Business sem internet"
            waBlocked -> "WhatsApp sem internet"
            else -> "WA Business sem internet"
        }

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle(title)
            .setContentText("Toque em Liberar para restaurar")
            .setSmallIcon(R.drawable.ic_tile)
            .setOngoing(true)
            .setSilent(true)
            .addAction(0, "Liberar Tudo", unblockPending)
            .build()
    }

    class UnblockReceiver : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent?) {
            if (intent?.action == ACTION_UNBLOCK) {
                WhatsAppBlocker.unblockAll(context)
            }
        }
    }

    class KeepAliveReceiver : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent?) {
            Log.d(TAG, "KeepAlive disparado")
            if (WhatsAppBlocker.isAnyBlocked(context)) {
                if (!isRunning) {
                    Log.d(TAG, "VPN morta, reiniciando...")
                    start(context)
                } else {
                    Log.d(TAG, "VPN ainda ativa, tudo OK")
                }
            } else {
                Log.d(TAG, "Nada bloqueado, cancelando keepalive")
                cancelKeepAlive(context)
            }
        }
    }

    class BootReceiver : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent?) {
            if (intent?.action == Intent.ACTION_BOOT_COMPLETED) {
                Log.d(TAG, "Boot completado, verificando estado...")
                if (WhatsAppBlocker.isAnyBlocked(context)) {
                    Log.d(TAG, "Reiniciando VPN após boot")
                    start(context)
                }
            }
        }
    }
}

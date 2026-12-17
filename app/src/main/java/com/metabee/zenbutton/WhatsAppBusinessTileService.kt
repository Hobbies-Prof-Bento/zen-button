package com.metabee.zenbutton

import android.content.Intent
import android.graphics.drawable.Icon
import android.net.VpnService
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

class WhatsAppBusinessTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        updateTileState()
    }

    override fun onClick() {
        super.onClick()

        val isBlocked = WhatsAppBlocker.isBusinessBlocked(this)

        if (isBlocked) {
            WhatsAppBlocker.setBusinessBlocked(this, false)
        } else {
            val vpnIntent = VpnService.prepare(this)
            if (vpnIntent != null) {
                openApp()
                return
            }
            WhatsAppBlocker.setBusinessBlocked(this, true)
        }

        updateTileState()
    }

    private fun openApp() {
        try {
            val intent = Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            // Android 14+: a versão com Intent lança exceção; usar PendingIntent
            if (android.os.Build.VERSION.SDK_INT >= 34) {
                startActivityAndCollapse(android.app.PendingIntent.getActivity(this, 0, intent,
                    android.app.PendingIntent.FLAG_IMMUTABLE or android.app.PendingIntent.FLAG_UPDATE_CURRENT))
            } else {
                @Suppress("DEPRECATION") startActivityAndCollapse(intent)
            }
        } catch (_: Exception) {}
    }

    private fun updateTileState() {
        val tile = qsTile ?: return
        val isBlocked = WhatsAppBlocker.isBusinessBlocked(this)

        tile.state = if (isBlocked) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        tile.label = if (isBlocked) getString(R.string.tile_biz_active) else getString(R.string.tile_biz_inactive)
        tile.icon = Icon.createWithResource(this, R.drawable.ic_tile_business)
        tile.updateTile()
    }
}

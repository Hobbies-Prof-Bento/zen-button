package com.metabee.zenbutton

import android.content.Intent
import android.graphics.drawable.Icon
import android.net.VpnService
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

class WhatsAppToggleTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        updateTileState()
    }

    override fun onClick() {
        super.onClick()

        val isBlocked = WhatsAppBlocker.isWhatsAppBlocked(this)

        if (isBlocked) {
            WhatsAppBlocker.setWhatsAppBlocked(this, false)
        } else {
            val vpnIntent = VpnService.prepare(this)
            if (vpnIntent != null) {
                openApp()
                return
            }
            WhatsAppBlocker.setWhatsAppBlocked(this, true)
        }

        updateTileState()
    }

    private fun openApp() {
        try {
            val intent = Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            startActivityAndCollapse(intent)
        } catch (_: Exception) {}
    }

    private fun updateTileState() {
        val tile = qsTile ?: return
        val isBlocked = WhatsAppBlocker.isWhatsAppBlocked(this)

        tile.state = if (isBlocked) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        tile.label = if (isBlocked) getString(R.string.tile_wa_active) else getString(R.string.tile_wa_inactive)
        tile.icon = Icon.createWithResource(this, R.drawable.ic_tile)
        tile.updateTile()
    }
}

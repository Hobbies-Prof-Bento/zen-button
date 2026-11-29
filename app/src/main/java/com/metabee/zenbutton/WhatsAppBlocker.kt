package com.metabee.zenbutton

import android.content.Context

object WhatsAppBlocker {

    private const val PREFS_NAME = "ZenButtonPrefs"
    private const val KEY_WA_BLOCKED = "whatsapp_blocked"
    private const val KEY_WA_BIZ_BLOCKED = "whatsapp_business_blocked"

    fun setWhatsAppBlocked(context: Context, blocked: Boolean) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_WA_BLOCKED, blocked).apply()
        syncVpn(context)
    }

    fun setBusinessBlocked(context: Context, blocked: Boolean) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_WA_BIZ_BLOCKED, blocked).apply()
        syncVpn(context)
    }

    fun isWhatsAppBlocked(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_WA_BLOCKED, false)
    }

    fun isBusinessBlocked(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_WA_BIZ_BLOCKED, false)
    }

    fun isAnyBlocked(context: Context): Boolean {
        return isWhatsAppBlocked(context) || isBusinessBlocked(context)
    }

    fun unblockAll(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit()
            .putBoolean(KEY_WA_BLOCKED, false)
            .putBoolean(KEY_WA_BIZ_BLOCKED, false)
            .apply()
        syncVpn(context)
    }

    private fun syncVpn(context: Context) {
        val waBlocked = isWhatsAppBlocked(context)
        val bizBlocked = isBusinessBlocked(context)

        if (waBlocked || bizBlocked) {
            WhatsAppVpnService.start(context)
        } else {
            WhatsAppVpnService.stop(context)
        }
    }
}

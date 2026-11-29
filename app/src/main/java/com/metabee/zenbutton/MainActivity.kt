package com.metabee.zenbutton

import android.app.Activity
import android.content.Intent
import android.net.VpnService
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.button.MaterialButton
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    companion object {
        private const val VPN_REQUEST_CODE = 100
        private const val VPN_REQUEST_CODE_BIZ = 101
    }

    private lateinit var waStatusTextView: TextView
    private lateinit var bizStatusTextView: TextView
    private lateinit var waToggleButton: MaterialButton
    private lateinit var bizToggleButton: MaterialButton

    private var pendingAction: (() -> Unit)? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        waStatusTextView = findViewById(R.id.waStatusTextView)
        bizStatusTextView = findViewById(R.id.bizStatusTextView)
        waToggleButton = findViewById(R.id.waToggleButton)
        bizToggleButton = findViewById(R.id.bizToggleButton)

        waToggleButton.setOnClickListener { toggleWhatsApp() }
        bizToggleButton.setOnClickListener { toggleBusiness() }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 200)
        }

        prepareVpnPermission()
    }

    private fun prepareVpnPermission() {
        val vpnIntent = VpnService.prepare(this)
        if (vpnIntent != null) {
            @Suppress("DEPRECATION")
            startActivityForResult(vpnIntent, VPN_REQUEST_CODE)
        }
    }

    override fun onResume() {
        super.onResume()
        updateUI()
    }

    private fun toggleWhatsApp() {
        if (WhatsAppBlocker.isWhatsAppBlocked(this)) {
            WhatsAppBlocker.setWhatsAppBlocked(this, false)
            updateUI()
        } else {
            requestVpnAndRun { WhatsAppBlocker.setWhatsAppBlocked(this, true); updateUI() }
        }
    }

    private fun toggleBusiness() {
        if (WhatsAppBlocker.isBusinessBlocked(this)) {
            WhatsAppBlocker.setBusinessBlocked(this, false)
            updateUI()
        } else {
            requestVpnAndRun { WhatsAppBlocker.setBusinessBlocked(this, true); updateUI() }
        }
    }

    private fun requestVpnAndRun(action: () -> Unit) {
        val vpnIntent = VpnService.prepare(this)
        if (vpnIntent != null) {
            pendingAction = action
            @Suppress("DEPRECATION")
            startActivityForResult(vpnIntent, VPN_REQUEST_CODE)
        } else {
            action()
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == VPN_REQUEST_CODE && resultCode == Activity.RESULT_OK) {
            pendingAction?.invoke()
            pendingAction = null
        }
    }

    private fun updateUI() {
        val waBlocked = WhatsAppBlocker.isWhatsAppBlocked(this)
        val bizBlocked = WhatsAppBlocker.isBusinessBlocked(this)

        waStatusTextView.text = if (waBlocked) getString(R.string.status_wa_blocked) else getString(R.string.status_wa_free)
        waStatusTextView.setTextColor(ContextCompat.getColor(this, if (waBlocked) R.color.zen_blocked else R.color.zen_green))
        waToggleButton.text = if (waBlocked) getString(R.string.button_wa_unblock) else getString(R.string.button_wa_block)

        bizStatusTextView.text = if (bizBlocked) getString(R.string.status_biz_blocked) else getString(R.string.status_biz_free)
        bizStatusTextView.setTextColor(ContextCompat.getColor(this, if (bizBlocked) R.color.zen_blocked else R.color.zen_green))
        bizToggleButton.text = if (bizBlocked) getString(R.string.button_biz_unblock) else getString(R.string.button_biz_block)
    }
}

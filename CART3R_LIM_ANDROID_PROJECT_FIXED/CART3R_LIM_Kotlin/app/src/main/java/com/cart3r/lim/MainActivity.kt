package com.cart3r.lim

import android.app.Activity
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
            gravity = Gravity.CENTER_HORIZONTAL
            setBackgroundColor(0xFF080808.toInt())
        }

        val title = TextView(this).apply {
            text = "CART3R.LIM"
            setTextColor(0xFFFF4444.toInt())
            textSize = 28f
            gravity = Gravity.CENTER
        }
        layout.addView(title, LinearLayout.LayoutParams(-1, -2))

        val info = TextView(this).apply {
            text = "Android 9+ • test prestazionale controllato"
            setTextColor(0xFFCCCCCC.toInt())
            textSize = 14f
            gravity = Gravity.CENTER
        }
        layout.addView(info, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 20 })

        status = TextView(this).apply {
            text = "Stato: pronto"
            setTextColor(0xFFFFFFFF.toInt())
            textSize = 18f
            gravity = Gravity.CENTER
        }
        layout.addView(status, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 36 })

        val start = Button(this).apply {
            text = "AVVIA TEST CONTROLLATO"
            setOnClickListener {
                val serviceIntent = Intent(this@MainActivity, StressService::class.java).apply {
                    action = StressService.ACTION_RUN_TEST
                }
                try {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        startForegroundService(serviceIntent)
                    } else {
                        startService(serviceIntent)
                    }
                    status.text = "Stato: test controllato attivo • arrestabile manualmente"
                } catch (e: Exception) {
                    status.text = "Avvio non riuscito: ${e.javaClass.simpleName}"
                }
            }
        }
        layout.addView(start, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 32 })

        val monitor = Button(this).apply {
            text = "AVVIA SERVIZIO IN MODALITÀ RIPOSO"
            setOnClickListener {
                val serviceIntent = Intent(this@MainActivity, StressService::class.java).apply {
                    action = StressService.ACTION_START_MONITORING
                }
                try {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        startForegroundService(serviceIntent)
                    } else {
                        startService(serviceIntent)
                    }
                    status.text = "Stato: servizio pronto, test non attivo"
                } catch (e: Exception) {
                    status.text = "Avvio non riuscito: ${e.javaClass.simpleName}"
                }
            }
        }
        layout.addView(monitor, LinearLayout.LayoutParams(-1, -2))

        val stop = Button(this).apply {
            text = "ARRESTA SERVIZIO"
            setOnClickListener {
                val serviceIntent = Intent(this@MainActivity, StressService::class.java).apply {
                    action = StressService.ACTION_STOP
                }
                try {
                    startService(serviceIntent)
                    status.text = "Stato: arresto richiesto"
                } catch (e: Exception) {
                    status.text = "Arresto non riuscito: ${e.javaClass.simpleName}"
                }
            }
        }
        layout.addView(stop, LinearLayout.LayoutParams(-1, -2))

        val note = TextView(this).apply {
            text = "Il test è manuale e continua fino all'arresto manuale. Usa un solo worker con carico intermittente e riserva al massimo 8 MiB. Arrestalo se il dispositivo si surriscalda o diventa instabile."
            setTextColor(0xFF999999.toInt())
            textSize = 12f
        }
        layout.addView(note, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 28 })

        setContentView(layout)
    }
}

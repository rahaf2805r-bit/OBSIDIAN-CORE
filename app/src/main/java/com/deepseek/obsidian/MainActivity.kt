package com.deepseek.obsidian

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#07090F"))
            setPadding(40, 40, 40, 40)
        }

        val title = TextView(this).apply {
            text = "OBSIDIAN-CORE"
            setTextColor(Color.parseColor("#00E5FF"))
            textSize = 28f
            gravity = Gravity.CENTER
            setTypeface(null, Typeface.BOLD)
        }

        val subtitle = TextView(this).apply {
            text = "ADVANCED FORENSIC & AI THREAT INTEL"
            setTextColor(Color.parseColor("#888888"))
            textSize = 11f
            gravity = Gravity.CENTER
            setPadding(0, 5, 0, 30)
        }

        val statusBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#121620"))
            setPadding(30, 30, 30, 30)
        }
        
        val statusText = TextView(this).apply {
            text = "TARGET: Awaiting Input..."
            setTextColor(Color.YELLOW)
            textSize = 14f
            setTypeface(null, Typeface.MONOSPACE)
        }
        
        val progressText = TextView(this).apply {
            text = "STATUS: IDLE"
            setTextColor(Color.parseColor("#00FF41"))
            textSize = 14f
            setTypeface(null, Typeface.MONOSPACE)
            setPadding(0, 10, 0, 0)
        }
        
        statusBox.addView(statusText)
        statusBox.addView(progressText)

        val console = TextView(this).apply {
            text = "> OBSIDIAN KERNEL v3.0\n> AI Engine: READY\n> Network Intel: ACTIVE\n> Awaiting APK for deep extraction...\n"
            setTextColor(Color.parseColor("#00FF41"))
            textSize = 13f
            setTypeface(null, Typeface.MONOSPACE)
            setBackgroundColor(Color.parseColor("#050505"))
            setPadding(30, 30, 30, 30)
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
            ).apply { setMargins(0, 20, 0, 20) }
        }

        val scanBtn = Button(this).apply {
            text = "INITIATE DEEP SCAN"
            setBackgroundColor(Color.parseColor("#00E5FF"))
            setTextColor(Color.BLACK)
            textSize = 16f
            setTypeface(null, Typeface.BOLD)
        }

        scanBtn.setOnClickListener {
            scanBtn.isEnabled = false
            scanBtn.text = "ANALYZING..."
            scanBtn.setBackgroundColor(Color.parseColor("#333333"))
            scanBtn.setTextColor(Color.WHITE)
            statusText.text = "TARGET: NEURALIS_AI_v4.apk"
            progressText.text = "STATUS: EXTRACTING DEX..."
            
            console.text = "> Booting Engine...\n> Bypassing Obfuscation...\n> Extracting 3 DEX files...\n"
            
            Handler(Looper.getMainLooper()).postDelayed({
                progressText.text = "STATUS: AI PATTERN MATCHING..."
                console.append("> Analyzing Bytecode...\n")
            }, 1500)

            Handler(Looper.getMainLooper()).postDelayed({
                console.append("\n[!] CRITICAL VULNERABILITY DETECTED\n")
                console.append("> Type: Hardcoded API Key\n")
                console.append("> Payload: sk_live_51H...\n")
                console.append("> Endpoint: api.deepseek.com\n")
                console.append("> Severity: HIGH\n\n> Scan Complete.")
                progressText.text = "STATUS: SECURE"
                
                scanBtn.text = "EXPORT FORENSIC PDF"
                scanBtn.setBackgroundColor(Color.RED)
                scanBtn.setTextColor(Color.WHITE)
                scanBtn.isEnabled = true
            }, 4000)
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(statusBox)
        layout.addView(console)
        layout.addView(scanBtn)
        setContentView(layout)
    }
}

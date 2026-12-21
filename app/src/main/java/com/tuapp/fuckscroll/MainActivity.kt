package com.tuapp.fuckscroll

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("fuckscroll_prefs", Context.MODE_PRIVATE)
        var isEnabled = prefs.getBoolean("enabled", true)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#0E1110"))
            setPadding(60, 120, 60, 60)
        }

        val title = TextView(this).apply {
            text = "FUCKSCROLL"
            textSize = 14f
            letterSpacing = 0.2f
            setTextColor(Color.parseColor("#6E7873"))
            gravity = Gravity.CENTER
        }
        root.addView(title)

        val centerBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
            )
        }

        val btnMain = TextView(this).apply {
            text = if (isEnabled) "ACTIVO" else "PAUSADO"
            textSize = 22f
            gravity = Gravity.CENTER
            setTextColor(Color.parseColor("#E6F4EC"))
            setPadding(100, 100, 100, 100)
            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(Color.parseColor("#161C19"))
                setStroke(4, Color.parseColor(if (isEnabled) "#39E58C" else "#444C48"))
            }
        }

        val statusHint = TextView(this).apply {
            text = "Toca para pausar/activar"
            textSize = 12f
            setTextColor(Color.parseColor("#5C6661"))
            setPadding(0, 48, 0, 0)
        }

        btnMain.setOnClickListener {
            isEnabled = !isEnabled
            prefs.edit().putBoolean("enabled", isEnabled).apply()
            btnMain.text = if (isEnabled) "ACTIVO" else "PAUSADO"
            (btnMain.background as GradientDrawable).setStroke(
                4, Color.parseColor(if (isEnabled) "#39E58C" else "#444C48")
            )
        }

        centerBox.addView(btnMain)
        centerBox.addView(statusHint)
        root.addView(centerBox)

        val optionsPanel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            visibility = View.GONE
            setPadding(40, 40, 40, 40)
            background = GradientDrawable().apply {
                cornerRadius = 24f
                setColor(Color.parseColor("#151B18"))
            }
        }

        val inputApps = EditText(this).apply {
            setText(
                prefs.getString(
                    "blocked_apps",
                    "com.instagram.android,com.zhiliaoapp.musically,com.google.android.youtube"
                )
            )
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            hint = "Paquetes separados por coma"
            textSize = 13f
        }

        val btnSave = TextView(this).apply {
            text = "Guardar apps"
            gravity = Gravity.CENTER
            setTextColor(Color.parseColor("#0E1110"))
            setPadding(0, 28, 0, 28)
            background = GradientDrawable().apply {
                cornerRadius = 16f
                setColor(Color.parseColor("#39E58C"))
            }
            setOnClickListener {
                prefs.edit().putString("blocked_apps", inputApps.text.toString()).apply()
                Toast.makeText(this@MainActivity, "Lista guardada", Toast.LENGTH_SHORT).show()
            }
        }

        val btnPerm = TextView(this).apply {
            text = "Abrir permiso de Accesibilidad"
            gravity = Gravity.CENTER
            setTextColor(Color.parseColor("#9BA8A1"))
            setPadding(0, 32, 0, 8)
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        optionsPanel.addView(inputApps)
        optionsPanel.addView(btnSave)
        optionsPanel.addView(btnPerm)
        root.addView(optionsPanel)

        val bottomBar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, 40, 0, 0)
        }

        val tabStatus = TextView(this).apply {
            text = "Estado"
            gravity = Gravity.CENTER
            setTextColor(Color.parseColor("#E6F4EC"))
            layoutParams = LinearLayout.LayoutParams(0, 120, 1f)
            setOnClickListener { optionsPanel.visibility = View.GONE }
        }

        val tabOptions = TextView(this).apply {
            text = "Opciones"
            gravity = Gravity.CENTER
            setTextColor(Color.parseColor("#7D8A83"))
            layoutParams = LinearLayout.LayoutParams(0, 120, 1f)
            setOnClickListener {
                optionsPanel.visibility =
                    if (optionsPanel.visibility == View.VISIBLE) View.GONE else View.VISIBLE
            }
        }

        bottomBar.addView(tabStatus)
        bottomBar.addView(tabOptions)
        root.addView(bottomBar)

        setContentView(root)
    }
}


find ~/FuckScroll -type f | sort
zip -r ~/storage/downloads/FuckScroll_src.zip ~/FuckScroll

cat << 'EOF' > ~/FuckScroll/app/src/main/java/com/tuapp/fuckscroll/MainActivity.kt
package com.tuapp.fuckscroll

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("fuckscroll_prefs", Context.MODE_PRIVATE)
        var isEnabled = prefs.getBoolean("enabled", true)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#0E1110"))
            setPadding(60, 120, 60, 60)
        }
        val title = TextView(this).apply {
            text = "FUCKSCROLL"
            textSize = 14f
            letterSpacing = 0.2f
            setTextColor(Color.parseColor("#6E7873"))
            gravity = Gravity.CENTER
        }
        root.addView(title)

        val centerBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f)
        }
        val btnMain = TextView(this).apply {
            text = if (isEnabled) "ACTIVO" else "PAUSADO"
            textSize = 22f
            gravity = Gravity.CENTER
            setTextColor(Color.parseColor("#E6F4EC"))
            setPadding(100, 100, 100, 100)
            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(Color.parseColor("#161C19"))
                setStroke(4, Color.parseColor(if (isEnabled) "#39E58C" else "#444C48"))
            }
        }
        val statusHint = TextView(this).apply {
            text = "Toca para pausar/activar"
            textSize = 12f
            setTextColor(Color.parseColor("#5C6661"))
            setPadding(0, 48, 0, 0)
        }
        btnMain.setOnClickListener {
            isEnabled = !isEnabled
            prefs.edit().putBoolean("enabled", isEnabled).apply()
            btnMain.text = if (isEnabled) "ACTIVO" else "PAUSADO"
            (btnMain.background as GradientDrawable).setStroke(4, Color.parseColor(if (isEnabled) "#39E58C" else "#444C48"))
        }
        centerBox.addView(btnMain)
        centerBox.addView(statusHint)
        root.addView(centerBox)

        val optionsPanel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            visibility = View.GONE
            setPadding(40, 40, 40, 40)
            background = GradientDrawable().apply {
                cornerRadius = 24f
                setColor(Color.parseColor("#151B18"))
            }
        }
        val inputApps = EditText(this).apply {
            setText(prefs.getString("blocked_apps", "com.instagram.android,com.zhiliaoapp.musically,com.google.android.youtube"))
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            hint = "Paquetes separados por coma"
            textSize = 13f
        }
        val btnSave = TextView(this).apply {
            text = "Guardar apps"
            gravity = Gravity.CENTER
            setTextColor(Color.parseColor("#0E1110"))
            setPadding(0, 28, 0, 28)
            background = GradientDrawable().apply {
                cornerRadius = 16f
                setColor(Color.parseColor("#39E58C"))
            }
            setOnClickListener {
                prefs.edit().putString("blocked_apps", inputApps.text.toString()).apply()
                Toast.makeText(this@MainActivity, "Lista guardada", Toast.LENGTH_SHORT).show()
            }
        }
        val btnPerm = TextView(this).apply {
            text = "Abrir permiso de Accesibilidad"
            gravity = Gravity.CENTER
            setTextColor(Color.parseColor("#9BA8A1"))
            setPadding(0, 32, 0, 8)
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        }
        optionsPanel.addView(inputApps)
        optionsPanel.addView(btnSave)
        optionsPanel.addView(btnPerm)
        root.addView(optionsPanel)

        val bottomBar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, 40, 0, 0)
        }
        val tabStatus = TextView(this).apply {
            text = "Estado"
            gravity = Gravity.CENTER
            setTextColor(Color.parseColor("#E6F4EC"))
            layoutParams = LinearLayout.LayoutParams(0, 120, 1f)
            setOnClickListener { optionsPanel.visibility = View.GONE }
        }
        val tabOptions = TextView(this).apply {
            text = "Opciones"
            gravity = Gravity.CENTER
            setTextColor(Color.parseColor("#7D8A83"))
            layoutParams = LinearLayout.LayoutParams(0, 120, 1f)
            setOnClickListener { optionsPanel.visibility = if (optionsPanel.visibility == View.VISIBLE) View.GONE else View.VISIBLE }
        }
        bottomBar.addView(tabStatus)
        bottomBar.addView(tabOptions)
        root.addView(bottomBar)

        setContentView(root)
    }
}

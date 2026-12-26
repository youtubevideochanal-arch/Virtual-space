package com.example.recordingspace

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : Activity() {
    private lateinit var list: LinearLayout
    private val imported = mutableListOf<String>()

    private val apkPicker = registerForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                contentResolver.takePersistableUriPermission(
                    uri, Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (_: Exception) { }
            val name = uri.lastPathSegment?.substringAfterLast('/') ?: "Imported APK"
            imported.add(name)
            renderApps()
            Toast.makeText(this, "APK added to import list", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(248, 249, 251)
        window.navigationBarColor = android.graphics.Color.rgb(248, 249, 251)
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or
            View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
            setBackgroundColor(android.graphics.Color.rgb(248, 249, 251))
        }

        val title = TextView(this).apply {
            text = "Recording Space"
            textSize = 26f
            setTextColor(android.graphics.Color.rgb(25, 35, 52))
            typeface = android.graphics.Typeface.DEFAULT_BOLD
        }
        page.addView(title)

        val subtitle = TextView(this).apply {
            text = "Your simple workspace"
            textSize = 14f
            setTextColor(android.graphics.Color.rgb(105, 115, 130))
            setPadding(0, 6, 0, 22)
        }
        page.addView(subtitle)

        val add = Button(this).apply {
            text = "+  Add APK"
            isAllCaps = false
            textSize = 16f
            setOnClickListener { apkPicker.launch(arrayOf("application/vnd.android.package-archive")) }
        }
        page.addView(add, LinearLayout.LayoutParams(-1, -2))

        val heading = TextView(this).apply {
            text = "Imported APK files"
            textSize = 18f
            typeface = android.graphics.Typeface.DEFAULT_BOLD
            setTextColor(android.graphics.Color.rgb(25, 35, 52))
            setPadding(0, 28, 0, 12)
        }
        page.addView(heading)

        list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        val scroll = ScrollView(this).apply { addView(list) }
        page.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        val note = TextView(this).apply {
            text = "Imported files are listed here. This starter app does not install or run guest APKs."
            textSize = 12f
            setTextColor(android.graphics.Color.rgb(115, 122, 135))
            setPadding(0, 18, 0, 0)
        }
        page.addView(note)

        setContentView(page)
        renderApps()
    }

    private fun renderApps() {
        list.removeAllViews()
        if (imported.isEmpty()) {
            val empty = TextView(this).apply {
                text = "No APK files yet"
                textSize = 14f
                setTextColor(android.graphics.Color.GRAY)
                gravity = Gravity.CENTER
                setPadding(12, 32, 12, 32)
            }
            list.addView(empty)
        } else {
            imported.forEachIndexed { index, name ->
                val row = LinearLayout(this).apply {
                    orientation = LinearLayout.HORIZONTAL
                    gravity = Gravity.CENTER_VERTICAL
                    setPadding(14, 14, 14, 14)
                    setBackgroundColor(android.graphics.Color.WHITE)
                }
                val label = TextView(this).apply {
                    text = name
                    textSize = 15f
                    setTextColor(android.graphics.Color.rgb(35, 45, 60))
                }
                row.addView(label, LinearLayout.LayoutParams(0, -2, 1f))
                val remove = Button(this).apply {
                    text = "Remove"
                    isAllCaps = false
                    setOnClickListener {
                        imported.removeAt(index)
                        renderApps()
                    }
                }
                row.addView(remove)
                val params = LinearLayout.LayoutParams(-1, -2)
                params.bottomMargin = 8
                list.addView(row, params)
            }
        }
    }
}

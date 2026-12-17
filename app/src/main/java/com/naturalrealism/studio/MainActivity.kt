package com.naturalrealism.studio

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    private val bg = 0xFF090A0D.toInt()
    private val panel = 0xFF15171D.toInt()
    private val red = 0xFFE50914.toInt()
    private val muted = 0xFF9A9DA7.toInt()
    private lateinit var selectedLabel: TextView
    private var selectedVideo: Uri? = null

    private val pickVideo = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            selectedVideo = uri
            try { contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) } catch (_: Exception) {}
            selectedLabel.text = "VIDEO SELECTED\\n${uri.lastPathSegment ?: "Ready to process"}"
            Toast.makeText(this, "Video selected", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        buildScreen()
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, android.graphics.Typeface.BOLD)
        }

    private fun button(label: String, primary: Boolean = false, action: () -> Unit): Button =
        Button(this).apply {
            text = label
            isAllCaps = false
            textSize = 15f
            setTextColor(if (primary) 0xFFFFFFFF.toInt() else 0xFFE9E9EC.toInt())
            backgroundTintList = android.content.res.ColorStateList.valueOf(if (primary) red else 0xFF292C34.toInt())
            setOnClickListener { action() }
        }

    private fun buildScreen() {
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 18, 22, 20)
            setBackgroundColor(bg)
        }
        val scroll = android.widget.ScrollView(this).apply { addView(page) }

        val brand = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        val mark = text("NR", 19f, 0xFFFFFFFF.toInt(), true).apply {
            gravity = Gravity.CENTER
            setBackgroundColor(red)
            setPadding(13, 12, 13, 12)
        }
        brand.addView(mark)
        val brandText = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(12,0,0,0) }
        brandText.addView(text("NATURAL REALISM", 17f, 0xFFFFFFFF.toInt(), true))
        brandText.addView(text("STUDIO  •  VIDEO ENGINE", 10f, muted, true))
        brand.addView(brandText)
        brand.addView(View(this), LinearLayout.LayoutParams(0, 1, 1f))
        brand.addView(text("LOCAL MODE", 10f, 0xFF72D69A.toInt(), true))
        page.addView(brand)

        page.addView(space(28))
        page.addView(text("Your video.", 30f, 0xFFFFFFFF.toInt(), true))
        page.addView(text("Naturally better.", 30f, red, true))
        page.addView(space(7))
        page.addView(text("A clean, local-first workspace for video processing.", 14f, muted))
        page.addView(space(22))

        val selectPanel = card()
        selectPanel.addView(text("START A NEW PROJECT", 11f, red, true))
        selectPanel.addView(space(12))
        selectPanel.addView(text("Choose a video from your device", 18f, 0xFFFFFFFF.toInt(), true))
        selectPanel.addView(space(5))
        selectedLabel = text("MP4  •  MOV  •  VIDEOS", 12f, muted)
        selectPanel.addView(selectedLabel)
        selectPanel.addView(space(14))
        selectPanel.addView(button("＋  Select video", true) { pickVideo.launch(arrayOf("video/*")) })
        page.addView(selectPanel)

        page.addView(space(20))
        page.addView(text("EXPORT TARGETS", 11f, muted, true))
        page.addView(space(9))
        val targets = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        targets.addView(metric("1080p", "Resolution"), LinearLayout.LayoutParams(0, -2, 1f))
        targets.addView(spaceHorizontal(10))
        targets.addView(metric("60 FPS", "Frame rate target"), LinearLayout.LayoutParams(0, -2, 1f))
        page.addView(targets)

        page.addView(space(22))
        page.addView(text("STUDIO TOOLS", 11f, muted, true))
        page.addView(space(9))
        val tools = listOf("Video trim", "Clip sequence", "Image tuning", "Audio settings")
        tools.forEach { item ->
            val row = card()
            row.orientation = LinearLayout.HORIZONTAL
            row.gravity = Gravity.CENTER_VERTICAL
            row.addView(text("✦", 18f, red, true))
            row.addView(text(item, 15f, 0xFFEDEEF2.toInt(), true).apply { setPadding(14,0,0,0) })
            row.addView(View(this), LinearLayout.LayoutParams(0,1,1f))
            row.addView(text("COMING NEXT", 9f, muted, true))
            page.addView(row)
            page.addView(space(8))
        }
        page.addView(space(16))
        page.addView(text("PRIVATE BY DESIGN", 11f, 0xFFFFFFFF.toInt(), true))
        page.addView(space(4))
        page.addView(text("Your selected video stays on your device. This starter build currently provides video selection and the studio interface; export and editing tools are the next implementation stage.", 12f, muted))
        page.addView(space(20))
        page.addView(text("NATURAL REALISM STUDIO  ©  2026", 10f, muted).apply { gravity = Gravity.CENTER })
        setContentView(scroll)
    }

    private fun card(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(16, 16, 16, 16)
        background = android.graphics.drawable.GradientDrawable().apply {
            setColor(panel); cornerRadius = 22f
            setStroke(1, 0xFF292C34.toInt())
        }
    }

    private fun metric(value: String, caption: String): LinearLayout = card().apply {
        addView(text(value, 22f, 0xFFFFFFFF.toInt(), true))
        addView(space(3))
        addView(text(caption, 11f, muted))
    }

    private fun space(h: Int) = View(this).apply { layoutParams = LinearLayout.LayoutParams(1, h) }
    private fun spaceHorizontal(w: Int) = View(this).apply { layoutParams = LinearLayout.LayoutParams(w, 1) }
}

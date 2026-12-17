package com.chattingai.app

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var chatArea: LinearLayout
    private lateinit var input: EditText
    private lateinit var scroll: ScrollView

    private val bg = Color.rgb(13, 16, 35)
    private val panel = Color.rgb(25, 29, 55)
    private val purple = Color.rgb(117, 91, 255)
    private val white = Color.WHITE
    private val muted = Color.rgb(170, 176, 205)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(12), dp(16), dp(12))
            setBackgroundColor(bg)
        }

        val header = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
            orientation = LinearLayout.HORIZONTAL
        }

        val logo = TextView(this).apply {
            text = "AI"
            textSize = 20f
            gravity = Gravity.CENTER
            setTextColor(white)
            typeface = Typeface.DEFAULT_BOLD
            background = rounded(purple, 16)
        }
        header.addView(logo, LinearLayout.LayoutParams(dp(48), dp(48)))

        val brand = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), 0, 0, 0)
        }
        brand.addView(label("Chatting AI", 20f, white, true))
        brand.addView(label("Your AI Assistant", 12f, muted))
        header.addView(brand, LinearLayout.LayoutParams(0, -2, 1f))

        val menu = TextView(this).apply {
            text = "⋮"
            textSize = 28f
            setTextColor(white)
            gravity = Gravity.CENTER
        }
        header.addView(menu, LinearLayout.LayoutParams(dp(40), dp(48)))
        root.addView(header)

        val welcome = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(8), dp(35), dp(8), dp(25))
        }

        val icon = TextView(this).apply {
            text = "✦"
            textSize = 42f
            gravity = Gravity.CENTER
            setTextColor(white)
            background = rounded(purple, 28)
        }
        welcome.addView(icon, LinearLayout.LayoutParams(dp(76), dp(76)))
        welcome.addView(label("Hello! আমি Chatting AI", 23f, white, true))
        welcome.addView(label("আজ তোমাকে কীভাবে সাহায্য করতে পারি?", 14f, muted))
        root.addView(welcome)

        val suggestions = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        suggestions.addView(label("তুমি আমাকে যা জিজ্ঞাসা করতে পারো", 14f, muted, true))
        addSuggestion(suggestions, "✦  নতুন কিছু শেখাও")
        addSuggestion(suggestions, "✦  একটি ব্যবসার আইডিয়া দাও")
        addSuggestion(suggestions, "✦  একটি সুন্দর গল্প লেখো")
        addSuggestion(suggestions, "✦  আমার প্রশ্নের উত্তর দাও")
        root.addView(suggestions)

        scroll = ScrollView(this)
        chatArea = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(15), 0, dp(15))
        }
        scroll.addView(chatArea)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        val composer = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(8), dp(7), dp(8), dp(7))
            background = rounded(panel, 24)
        }

        input = EditText(this).apply {
            hint = "Chatting AI-কে কিছু জিজ্ঞাসা করো..."
            setHintTextColor(muted)
            setTextColor(white)
            textSize = 14f
            maxLines = 4
            imeOptions = EditorInfo.IME_ACTION_SEND
            setPadding(dp(12), dp(10), dp(8), dp(10))
            background = null
            setOnEditorActionListener { _, actionId, _ ->
                if (actionId == EditorInfo.IME_ACTION_SEND) {
                    sendMessage()
                    true
                } else {
                    false
                }
            }
        }
        composer.addView(input, LinearLayout.LayoutParams(0, -2, 1f))

        val send = TextView(this).apply {
            text = "➤"
            textSize = 22f
            gravity = Gravity.CENTER
            setTextColor(white)
            background = rounded(purple, 18)
            setOnClickListener { sendMessage() }
        }
        composer.addView(send, LinearLayout.LayoutParams(dp(48), dp(48)))
        root.addView(composer)

        root.addView(
            label(
                "Chatting AI can make mistakes. Check important information.",
                10f,
                muted
            ).apply {
                gravity = Gravity.CENTER
                setPadding(0, dp(8), 0, 0)
            }
        )

        setContentView(root)
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun label(
        text: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            if (bold) typeface = Typeface.DEFAULT_BOLD
            setPadding(0, dp(4), 0, dp(4))
        }
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun addSuggestion(parent: LinearLayout, text: String) {
        val item = TextView(this).apply {
            this.text = text
            textSize = 14f
            setTextColor(white)
            setPadding(dp(14), dp(13), dp(14), dp(13))
            background = rounded(panel, 16)

            setOnClickListener {
                input.setText(text.substringAfter("  "))
                input.setSelection(input.text.length)
            }
        }

        val params = LinearLayout.LayoutParams(-1, -2)
        params.setMargins(0, dp(7), 0, dp(7))
        parent.addView(item, params)
    }

    private fun sendMessage() {
        val message = input.text.toString().trim()
        if (message.isEmpty()) return

        chatArea.addView(chatBubble(message, true))
        input.setText("")
        chatArea.addView(
            chatBubble(
                "তোমার বার্তাটি পেয়েছি! আমি Chatting AI-এর প্রাথমিক সংস্করণ। বাস্তব AI মডেলের সংযোগ পরবর্তী ধাপে যুক্ত করতে হবে।",
                false
            )
        )

        scroll.post { scroll.fullScroll(View.FOCUS_DOWN) }
    }

    private fun chatBubble(message: String, user: Boolean): View {
        val row = LinearLayout(this).apply {
            gravity = if (user) Gravity.END else Gravity.START
            setPadding(0, dp(7), 0, dp(7))
        }

        val bubble = TextView(this).apply {
            text = message
            textSize = 15f
            setTextColor(white)
            setPadding(dp(15), dp(12), dp(15), dp(12))
            background = rounded(if (user) purple else panel, 18)
            maxWidth = (resources.displayMetrics.widthPixels * 0.8f).toInt()
        }

        row.addView(bubble)
        return row
    }
}

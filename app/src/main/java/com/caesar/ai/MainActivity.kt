package com.caesar.ai

import android.os.Bundle
import android.widget.*
import android.graphics.Color
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 50, 30, 30)
        layout.setBackgroundColor(Color.rgb(12, 15, 25))

        val title = TextView(this)
        title.text = "CAESAR"
        title.textSize = 34f
        title.setTextColor(Color.CYAN)

        val subtitle = TextView(this)
        subtitle.text = "Your Personal AI Assistant"
        subtitle.textSize = 16f
        subtitle.setTextColor(Color.WHITE)

        val greeting = TextView(this)
        greeting.text = "\nHello. I am Caesar.\nHow may I assist you?"
        greeting.textSize = 20f
        greeting.setTextColor(Color.WHITE)

        val input = EditText(this)
        input.hint = "Talk to Caesar..."
        input.setTextColor(Color.WHITE)
        input.setHintTextColor(Color.GRAY)

        val button = Button(this)
        button.text = "SEND"

        val response = TextView(this)
        response.text = ""
        response.textSize = 16f
        response.setTextColor(Color.CYAN)

        button.setOnClickListener {
            response.text =
                "Caesar: Your command has been received. AI connection coming soon."
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(greeting)
        layout.addView(input)
        layout.addView(button)
        layout.addView(response)

        setContentView(layout)
    }
}

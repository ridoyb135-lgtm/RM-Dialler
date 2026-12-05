
package com.rmdialler

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val red = Color.rgb(183, 28, 28)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 30, 24, 30)
            setBackgroundColor(red)
        }

        val title = TextView(this).apply {
            text = "RM Dialler"
            textSize = 32f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "সরকার কমিউনিকেশন"
            textSize = 17f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val number = EditText(this).apply {
            hint = "Enter phone number"
            textSize = 22f
            setTextColor(Color.BLACK)
            setHintTextColor(Color.GRAY)
            setSingleLine(true)
            setPadding(16, 14, 16, 14)
            setBackgroundColor(Color.WHITE)
        }

        layout.addView(title)
        layout.addView(subtitle)

        val space = TextView(this)
        space.height = 35
        layout.addView(space)

        layout.addView(number)

        val call = Button(this).apply {
            text = "CALL"
            textSize = 18f
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "SIP connection will be added next",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        layout.addView(call)

        val history = Button(this).apply {
            text = "Call History"
        }

        layout.addView(history)

        val contacts = Button(this).apply {
            text = "Contacts"
        }

        layout.addView(contacts)

        val support = Button(this).apply {
            text = "Contact & Support"
        }

        layout.addView(support)

        setContentView(layout)
    }
}

package com.rmdialler

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.content.Intent
import android.net.Uri
import android.widget.*

class MainActivity : Activity() {

    private val red = Color.rgb(183, 28, 28)
    private val white = Color.WHITE
    private val black = Color.BLACK

    private lateinit var root: LinearLayout
    private lateinit var number: EditText

    private val facebookUrl =
        "https://www.facebook.com/RidoyBiswasRM"

    private val whatsappNumber = "01320828660"
    private val contactNumber = "01320828660"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showLogin()
    }

    private fun makeLayout(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
            setBackgroundColor(red)
        }
    }

    private fun addTitle(layout: LinearLayout) {
        val title = TextView(this).apply {
            text = "RM Dialler"
            textSize = 32f
            setTextColor(white)
            gravity = Gravity.CENTER
        }
        layout.addView(title)
    }

    private fun showLogin() {
        root = makeLayout()
        addTitle(root)

        val heading = TextView(this).apply {
            text = "\nSIP ACCOUNT LOGIN"
            textSize = 20f
            setTextColor(white)
        }
        root.addView(heading)

        val username = EditText(this).apply {
            hint = "SIP Username (09XXXXXXXXX)"
            inputType = 3
            setSingleLine(true)
            setTextColor(black)
            setHintTextColor(Color.GRAY)
            setBackgroundColor(white)
        }
        root.addView(username, matchWidth())

        val password = EditText(this).apply {
            hint = "SIP Password"
            inputType = 129
            setSingleLine(true)
            setTextColor(black)
            setHintTextColor(Color.GRAY)
            setBackgroundColor(white)
        }
        root.addView(password, matchWidth())

        val server = TextView(this).apply {
            text = "\nServer: sip.amarip.net\nPort: 5060 | UDP"
            textSize = 15f
            setTextColor(white)
            gravity = Gravity.CENTER
        }
        root.addView(server)

        val login = Button(this).apply {
            text = "LOGIN"
            setOnClickListener {
                val user = username.text.toString().trim()
                val pass = password.text.toString()

                if (!user.matches(Regex("09[0-9]{9}"))) {
                    username.error = "Enter a valid 11-digit username"
                } else if (pass.isBlank()) {
                    password.error = "Enter SIP password"
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Demo only: SIP connection is not configured yet",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
        root.addView(login, matchWidth())

        val contact = Button(this).apply {
            text = "CONTACT & SUPPORT"
            setOnClickListener { showContact() }
        }
        root.addView(contact, matchWidth())

        setContentView(root)
    }

    private fun showDialer() {
        root = makeLayout()
        addTitle(root)

        val balance = TextView(this).apply {
            text = "\nBalance: Not connected"
            textSize = 18f
            setTextColor(white)
        }
        root.addView(balance)

        number = EditText(this).apply {
            hint = "Enter phone number"
            textSize = 24f
            gravity = Gravity.CENTER
            inputType = 3
            setTextColor(black)
            setHintTextColor(Color.GRAY)
            setBackgroundColor(white)
        }
        root.addView(number, matchWidth())

        val keys = listOf(
            "1", "2", "3",
            "4", "5", "6",
            "7", "8", "9",
            "*", "0", "#"
        )

        for (i in keys.indices step 3) {
            val row = LinearLayout(this).apply {
                gravity = Gravity.CENTER
            }

            for (j in i until minOf(i + 3, keys.size)) {
                val key = Button(this).apply {
                    text = keys[j]
                    textSize = 22f
                    setOnClickListener {
                        number.append(keys[j])
                    }
                }
                row.addView(key, LinearLayout.LayoutParams(0, 58, 1f))
            }
            root.addView(row)
        }

        val call = Button(this).apply {
            text = "CALL"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "SIP connection is not configured yet",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
        root.addView(call, matchWidth())

        val history = Button(this).apply {
            text = "Call History"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Call history will be added",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
        root.addView(history, matchWidth())

        val contact = Button(this).apply {
            text = "CONTACT & SUPPORT"
            setOnClickListener { showContact() }
        }
        root.addView(contact, matchWidth())

        val logout = Button(this).apply {
            text = "LOGOUT"
            setOnClickListener { showLogin() }
        }
        root.addView(logout, matchWidth())

        setContentView(root)
    }

    private fun showContact() {
        root = makeLayout()
        addTitle(root)

        val heading = TextView(this).apply {
            text = "\nCONTACT & SUPPORT"
            textSize = 22f
            setTextColor(white)
            gravity = Gravity.CENTER
        }
        root.addView(heading)

        val facebook = Button(this).apply {
            text = "FACEBOOK"
            setOnClickListener {
                openLink(facebookUrl)
            }
        }
        root.addView(facebook, matchWidth())

        val whatsapp = Button(this).apply {
            text = "WHATSAPP: $whatsappNumber"
            setOnClickListener {
                openLink(
                    "https://wa.me/88$whatsappNumber"
                )
            }
        }
        root.addView(whatsapp, matchWidth())

        val phone = Button(this).apply {
            text = "CONTACT NUMBER: $contactNumber"
            setOnClickListener {
                val intent = Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:$contactNumber")
                )
                startActivity(intent)
            }
        }
        root.addView(phone, matchWidth())

        val back = Button(this).apply {
            text = "BACK"
            setOnClickListener { showLogin() }
        }
        root.addView(back, matchWidth())

        setContentView(root)
    }

    private fun openLink(url: String) {
        try {
            startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse(url))
            )
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Unable to open link",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun matchWidth(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply {
            setMargins(0, 8, 0, 8)
        }
    }
}

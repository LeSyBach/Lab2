package com.example.lab2

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupBusinessCard()
    }

    private fun setupBusinessCard() {
        val nameTextView = findViewById<TextView>(R.id.nameTextView)
        val titleTextView = findViewById<TextView>(R.id.titleTextView)
        val phoneButton = findViewById<Button>(R.id.phoneButton)
        val shareButton = findViewById<Button>(R.id.shareButton)
        val emailButton = findViewById<Button>(R.id.emailButton)
        val profileImage = findViewById<ImageView>(R.id.profileImage)

        // Set up business card information - Bach Le Sy's information
        nameTextView.text = "Bach Le Sy"
        titleTextView.text = "Android Developer"

        // Phone button click listener
        phoneButton.setOnClickListener {
            val phoneNumber = "+84 123456789"
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:${phoneNumber.replace("[^0-9+]".toRegex(), "")}")
            }
            startActivity(intent)
        }

        // Share button click listener
        shareButton.setOnClickListener {
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "@bachlezy")
            }
            startActivity(Intent.createChooser(shareIntent, "Share via"))
        }

        // Email button click listener
        emailButton.setOnClickListener {
            val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:bachls.24it@vku.udn.vn")
            }
            startActivity(emailIntent)
        }
    }
}

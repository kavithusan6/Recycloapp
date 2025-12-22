package com.example.myapplication

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)



        val btnNavigategetSignout: TextView = findViewById(R.id.textView13)
        btnNavigategetSignout.setOnClickListener {
            val intent = Intent(this, GetstartActivity::class.java)
            startActivity(intent)

        }
        val btnNavigategeteditpro: ImageView = findViewById(R.id.imageView15)
        btnNavigategeteditpro.setOnClickListener {
            val intent = Intent(this, ProfileEditActivity::class.java)
            startActivity(intent)

        }
        val btnNavigategethome: ImageButton = findViewById(R.id.home)
        btnNavigategethome.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)

        }

        val btnNavigategetview: ImageButton = findViewById(R.id.view)
        btnNavigategetview.setOnClickListener {
            val intent = Intent(this, ViewActivity::class.java)
            startActivity(intent)

        }

        val btnNavigategetprofile: ImageButton = findViewById(R.id.profile)
        btnNavigategetprofile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)

        }

        val btnNavigategetscan: ImageButton = findViewById(R.id.scan)
        btnNavigategetscan.setOnClickListener {
            val intent = Intent(this, ScanActivity::class.java)
            startActivity(intent)

        }

        val btnNavigategetmap: ImageButton = findViewById(R.id.map)
        btnNavigategetmap.setOnClickListener {
            val intent = Intent(this, MapActivity::class.java)
            startActivity(intent)

        }

    }
}
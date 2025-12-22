package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)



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
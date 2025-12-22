package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ReduceActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_reduce)

        val btnNavigate: TextView = findViewById(R.id.tvNext)
        btnNavigate.setOnClickListener {
            val intent = Intent(this, ReuseActivity::class.java)
            startActivity(intent)

        }

        val btnNavigateget: TextView = findViewById(R.id.tvSkip)
        btnNavigateget.setOnClickListener {
            val intent = Intent(this, GetstartActivity::class.java)
            startActivity(intent)

        }
    }
}
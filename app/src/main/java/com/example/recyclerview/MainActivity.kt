package com.example.recyclerview

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {
    private lateinit var btnb: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        btnb = findViewById(R.id.butt1)
        btnb.setOnClickListener {
            val intent = Intent(this, BoissonMenu::class.java)
            startActivity(intent)
        }
        val btnPatisseries: Button = findViewById(R.id.butt12)
        btnPatisseries.setOnClickListener {
            startActivity(Intent(this, PatisseriesActivity::class.java))
        }
    }
}
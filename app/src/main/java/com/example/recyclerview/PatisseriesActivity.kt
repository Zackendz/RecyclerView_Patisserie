package com.example.recyclerview

import Patisserie
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PatisseriesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_patisseries)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val listePatisseries = listOf(
            Patisserie("Croissant", "Pur beurre, croustillant",
                8, R.drawable.croissant),
            Patisserie("Pain au chocolat", "Deux barres de chocolat",
                9, R.drawable.pain_chocolat),
            Patisserie("Msemen", "Au miel et au beurre",
                6, R.drawable.msemen),
            Patisserie("Cheesecake", "Coulis de fruits rouges",
                25, R.drawable.cheesecake),
            Patisserie("Muffin", "Myrtilles",
                12, R.drawable.muffin)
        )
        val rvPatisseries: RecyclerView = findViewById(R.id.rvPatisseries)
        rvPatisseries.layoutManager = LinearLayoutManager(this)
        rvPatisseries.adapter = PatisserieAdapter(listePatisseries) { patisserie ->
            val message = "${patisserie.nom} : ${patisserie.prix} DH"
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }

    }
}
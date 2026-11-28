package com.br.mateus.posmoveis.prjsharedpreferences

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.content.edit

class MainActivity : AppCompatActivity() {

    private var ligado: Boolean = false

    private lateinit var sharedPreferences: SharedPreferences

    private lateinit var imgStar: ImageView
    private lateinit var btnAlternar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        imgStar = findViewById(R.id.img_star)

        sharedPreferences = getSharedPreferences("MeuApp", MODE_PRIVATE)

        ligado = sharedPreferences.getBoolean("isLigado", false)
        if (ligado) {
            imgStar.setImageResource(R.drawable.star_on)
        }

        btnAlternar = findViewById(R.id.btn_alternar)
        btnAlternar.setOnClickListener {
            ligado = !ligado
            if (ligado) {
                imgStar.setImageResource(R.drawable.star_on)
            } else {
                imgStar.setImageResource(R.drawable.star_off)
            }

            sharedPreferences.edit {
                putBoolean("isLigado", ligado)
            }
        }
    }
}
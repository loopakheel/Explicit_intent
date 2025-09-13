package com.example.aninterface

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
       val dark=findViewById<Button>(R.id.buttonDark)
        val light=findViewById<Button>(R.id.buttonLight)
        val layout=findViewById<LinearLayout>(R.id.mainLayout)
        dark.setOnClickListener{
            /// change to dark mode
          layout.setBackgroundResource(R.color.black)
        }
        light.setOnClickListener{
            layout.setBackgroundResource(R.color.yellow)
        }

    }
}
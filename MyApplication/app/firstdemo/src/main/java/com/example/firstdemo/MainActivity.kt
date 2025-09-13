package com.example.firstdemo

import android.os.Bundle
import android.widget.Button   // ✅ added this
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val buttonUpload = findViewById<Button>(R.id.buttonUpload)
        val buttonDownload = findViewById<Button>(R.id.buttonDownloade) // ✅ fixed spelling
            //val var are the the data structure in the kotlen just like the int double etc
    buttonUpload.setOnClickListener{
        Toast.makeText(applicationContext,"uploading... ", Toast.LENGTH_SHORT).show()
    }
        //Toast is same like the System.out.print in java
        //

    }
}

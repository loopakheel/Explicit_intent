package com.example.first_buttun

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        var upload=findViewById<Button>(R.id.buttonUpload);
        var download=findViewById<Button>(R.id.buttonDownloading);
        upload.setOnClickListener{
            Toast.makeText(applicationContext, "start uploading...", Toast.LENGTH_SHORT).show()

        }

        download.setOnClickListener{
            Toast.makeText(applicationContext,"Start downloading...",Toast.LENGTH_SHORT).show()
        }
        //next day start from the 35 minutes
    }
}

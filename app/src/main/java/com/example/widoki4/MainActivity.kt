package com.example.widoki4

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.SeekBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val mainImageView = findViewById<ImageView>(R.id.mainImageView);
        findViewById<Button>(R.id.buttonPies).setOnClickListener {
            mainImageView.setImageResource(R.drawable.ikona_pies)
        }
        findViewById<Button>(R.id.buttonKot).setOnClickListener {
            mainImageView.setImageResource(R.drawable.ikona_kot)
        }
        findViewById<Button>(R.id.buttonStrzykawka).setOnClickListener {
            mainImageView.setImageResource(R.drawable.ikona_strzykawka)
        }
        findViewById<SeekBar>(R.id.seekBar).setOnSeekBarChangeListener(
            object: SeekBar.OnSeekBarChangeListener{
                override fun onProgressChanged(
                    p0: SeekBar?,
                    p1: Int,
                    p2: Boolean
                ) {
                    mainImageView.alpha = 1-p1/100f
                }

                override fun onStartTrackingTouch(p0: SeekBar?) {
                }

                override fun onStopTrackingTouch(p0: SeekBar?) {
                }

            })
    }
}
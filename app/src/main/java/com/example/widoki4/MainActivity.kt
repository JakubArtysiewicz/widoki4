package com.example.widoki4

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.SeekBar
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
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val mainImageView = findViewById<ImageView>(R.id.mainImageView);
        val przezroczystoscSeekBar = findViewById<SeekBar>(R.id.seekBar);
        fun changeImage(img: Int, name: String){
            mainImageView.setImageResource(img)
            Toast.makeText(this,name, Toast.LENGTH_SHORT).show()
        }
        val lista = listOf(
            Pair(R.drawable.ikona_trollface,"Trollface"),
            Pair(R.drawable.ikona_kot,"Kot"),
            Pair(R.drawable.ikona_pies,"Pies"),
            Pair(R.drawable.ikona_strzykawka,"Strzykawka")
        )
        val buttons = mapOf(
            R.id.buttonTroll to lista[0],
            R.id.buttonKot to lista[1],
            R.id.buttonPies to lista[2],
            R.id.buttonStrzykawka to lista[3]
        )
        buttons.forEach { (buttonId, item) ->
            findViewById<Button>(buttonId).setOnClickListener {
                changeImage(item.first, item.second)
            }
        }
//        findViewById<Button>(R.id.buttonTroll).setOnClickListener {
//            changeImage(R.drawable.ikona_trollface,"Trollface")
//        }
//        findViewById<Button>(R.id.buttonPies).setOnClickListener {
//            changeImage(R.drawable.ikona_pies,"Pies")
//        }
//        findViewById<Button>(R.id.buttonKot).setOnClickListener {
//            changeImage(R.drawable.ikona_kot,"Kot")
//        }
//        findViewById<Button>(R.id.buttonStrzykawka).setOnClickListener {
//            changeImage(R.drawable.ikona_strzykawka,"Strzykawka")
//        }
        przezroczystoscSeekBar.setOnSeekBarChangeListener(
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
        findViewById<CheckBox>(R.id.ghostCheck).setOnCheckedChangeListener { button, bool ->
            if (bool){
                przezroczystoscSeekBar.progress = 40;
            }
            przezroczystoscSeekBar.isEnabled = !bool;
        }

        findViewById<Button>(R.id.buttonLosuj).setOnClickListener {
            val random = lista.random()
            changeImage(random.first,random.second)
        }
    }
}
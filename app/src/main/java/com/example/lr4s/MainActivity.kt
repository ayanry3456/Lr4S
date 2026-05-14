package com.example.lr4s

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var counter: Int = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val image = findViewById<ImageView>(R.id.imageView3)
        val button1 = findViewById<Button>(R.id.button6)
        val textView1 = findViewById<TextView>(R.id.textView)
        val buttonCounter = findViewById<Button>(R.id.button_count)

        button1.setOnClickListener {
            textView1.text = "Hello, friend!"
        }

        buttonCounter.setOnClickListener {
            textView1.text = "Я нажал на кнопку ${++counter} раз"
        }

        image.setOnClickListener {
            counter++

            val bgColor = when (counter % 3) {
                1 -> Color.parseColor("#FFEB3B")
                2 -> Color.parseColor("#B3E5FC")
                else -> Color.parseColor("#FFFFFF")
            }
            window.decorView.setBackgroundColor(bgColor)

            textView1.text = "Количество нажатий: $counter"
            textView1.textSize = (18 + counter).toFloat() // Размер шрифта динамически растёт
            textView1.setTextColor(if (counter % 2 == 0) Color.MAGENTA else Color.DKGRAY)
            textView1.typeface = if (counter % 2 == 0) android.graphics.Typeface.MONOSPACE else android.graphics.Typeface.SERIF
        }
    }
}
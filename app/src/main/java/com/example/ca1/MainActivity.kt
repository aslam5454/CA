package com.example.ca1

import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Date
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class MainActivity : AppCompatActivity() {
    lateinit var issuedate: EditText
    lateinit var returndate: EditText
    lateinit var click: Button

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        issuedate=findViewById(R.id.Et4)
        returndate=findViewById(R.id.Et5)
        click=findViewById(R.id.btn)

        click.setOnClickListener {
            var a=issuedate.text.toString()
            var b=returndate.text.toString()

            val today = LocalDate.now()

            val formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")

            val returnDateParsed = LocalDate.parse(b, formatter)

            if (today.isAfter(returnDateParsed)) {

                Toast.makeText(
                    this,
                    "you are fined Rs.100 per day after return date",
                    Toast.LENGTH_SHORT
                ).show()
            }else{
                Toast.makeText(
                    this,
                    "Return in time",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }




    }
}
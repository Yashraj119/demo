package com.example.ass2_q10_autocumplitetextview

import android.media.Rating
import android.os.Bundle
import android.view.View
import android.webkit.WebView
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.MultiAutoCompleteTextView
import android.widget.RatingBar
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(), AdapterView.OnItemSelectedListener {

    val colors = arrayOf("Red","Green","Blue","Black","Pink","Yellow")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val actv : AutoCompleteTextView = findViewById(R.id.autoCompleteTextView)
        val mactv : MultiAutoCompleteTextView = findViewById(R.id.multiAutoCompleteTextView)
        val sp : Spinner = findViewById(R.id.spinner)
        val rb : RatingBar = findViewById(R.id.ratingBar)
        val tv : TextView = findViewById(R.id.textView2)

        val months = arrayOf("January","February","March","April","May","June","July","August","September","Octomber","November","December")
        val ad : ArrayAdapter<String> = ArrayAdapter<String>(this,android.R.layout.simple_dropdown_item_1line,months)
        actv.setAdapter(ad)

        val states = arrayOf("Gujarat","Maharashtra","Madhya Pradesh","Tamil Nadu","Telangana","Andra Pradesh","Arunachal Pradesh")
        val adp : ArrayAdapter<String> = ArrayAdapter<String>(this,android.R.layout.simple_dropdown_item_1line,states)
        mactv.setAdapter(adp)

        mactv.setTokenizer(MultiAutoCompleteTextView.CommaTokenizer())

        val colors = arrayOf("Red","Green","Blue","Black","Pink","Yellow")
        val adap = ArrayAdapter(applicationContext,android.R.layout.simple_dropdown_item_1line,colors)
        sp.adapter = adap
        sp.onItemSelectedListener =this


        rb.numStars = 7
        rb.stepSize = 0.25f
        rb.setOnRatingBarChangeListener{ ratingBar,rating,fromUser ->
            tv.setText("Rating is :"+rb.rating+"/"+rb.numStars)
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onItemSelected(
        parent: AdapterView<*>?,
        view: View?,
        position: Int,
        id: Long
    ) {
        Toast.makeText(this,"Color Selected is : "+ colors[position], Toast.LENGTH_LONG).show()
    }

    override fun onNothingSelected(parent: AdapterView<*>?) {

    }
}
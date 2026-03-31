package com.bitcode.a05_02_2026_viewbindinganddatabinding_demo

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bitcode.a05_02_2026_viewbindinganddatabinding_demo.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var activityMainBinding: ActivityMainBinding
    private lateinit var students: ArrayList<Student>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        activityMainBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(activityMainBinding.root)
        students = ArrayList<Student>()
        for (i in 1..10) {
            students.add(
                Student(
                    i * 100 + 10,
                    "Student $i",
                    "Pune"
                )
            )
        }
        initViews()
    }

    fun initViews() {
        activityMainBinding.student = students[0]
//        activityMainBinding.txtWelcomeMessage.text = "Welcome!"
//        activityMainBinding.txtBatchDetails.text = "Android Feb 26"

        activityMainBinding.btnSubmit.setOnClickListener {
            Toast.makeText(this, "Button Clicked", Toast.LENGTH_LONG).show()
        }
    }
}
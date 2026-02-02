//Student Number: ST10489246
//Full Name: Grace Akoacha Takang


package com.example.bookstore

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    companion object {
        val bookNames = ArrayList<String>()
        val bookAuthors = ArrayList<String>()
        val bookRatings = ArrayList<Int>()
        val bookComments = ArrayList<String>()
    } //an array created to share the contents of the array between two screens
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val edtTitle = findViewById<EditText>(R.id.edtTitle)
        val edtAuthor = findViewById<EditText>(R.id.edtAuthor)
        val edtRating = findViewById<EditText>(R.id.edtRating)
        val edtComment = findViewById<EditText>(R.id.edtComment)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnNext = findViewById<Button>(R.id.btnNext)
        val btnExit = findViewById<Button>(R.id.btnExit)

        //when the user clicks the button they can add the book details
        btnAdd.setOnClickListener {
            val name = edtTitle.text.toString()
            val author = edtAuthor.text.toString()
            val rating = edtRating.text.toString()
            val comment = edtComment.text.toString()

            //if the input fields are not completed then an error message will appear(validation)
            if (name.isEmpty()||author.isEmpty()||rating.isEmpty()||comment.isEmpty()){
                Toast.makeText(this,"Please enter all the details of the book!",Toast.LENGTH_LONG).show()
            }else{
                val ratingTxt = rating.toInt()

                //this lines of code adds the user input into the arrays
                bookNames.add(name)
                bookAuthors.add(author)
                bookRatings.add(ratingTxt)
                bookComments.add(comment)

                //then after the contents are stored the input fields will be cleared
                edtTitle.text.clear()
                edtAuthor.text.clear()
                edtRating.text.clear()
                edtComment.text.clear()

                //a success message will be displayed
                Toast.makeText(this, "The books details has been added!", Toast.LENGTH_LONG).show()
            }
        }

        //this button will take the user to the Detailed View Screen
        btnNext.setOnClickListener {
            val intent= Intent(this, DetailedViewScreen::class.java)
            startActivity(intent)
        }

        //this button will let the user exit the app if clicked
        btnExit.setOnClickListener {
            finish()
        }

    }
}
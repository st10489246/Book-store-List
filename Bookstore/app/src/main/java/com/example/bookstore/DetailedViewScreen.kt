//Student Number:ST10489246
//FULL NAME: GRACE AKOACHA TAKANG

package com.example.bookstore

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailedViewScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detailed_view_screen)

        val txtAverageRating = findViewById<TextView>(R.id.txtAverageRating)
        val txtList = findViewById<TextView>(R.id.txtList)
        val btnBookDisplay =findViewById<Button>(R.id.btnBookDisplay)
        val btnAverageRating = findViewById<Button>(R.id.btnAverageRating)
        val btnReturn = findViewById<Button>(R.id.btnReturn)

        //when this button is clicked by the user the book details will be displayed on the screen
        btnBookDisplay.setOnClickListener {
            displayItems(txtList)
        }

        //when the user clicks the button the average rating will be displayed on the screen
        btnAverageRating.setOnClickListener {
            displayAverage(txtAverageRating)
        }

        //if this button is clicked by the user then it will lead them to the main screen
        btnReturn.setOnClickListener {
            finish()
        }

    }
}
//this is the method ensures that the book details are displayed on the screen
private fun displayItems(allBooks: TextView) {
    var allBookList = "All the books Available:\n"

    for (i in MainActivity.bookNames.indices) {
        allBookList += "${MainActivity.bookNames[i]}-${ MainActivity.bookAuthors[i]}-${ MainActivity.bookComments[i]}-${ MainActivity.bookRatings}\n"
    }
    allBooks.text = allBookList
}

//this method ensures that the average rating for the books are shown on the screen
private fun displayAverage(avgView: TextView) {
    var total = 0.0
    for (qty in MainActivity.bookRatings){
        total +=qty
    }
    val count = MainActivity.bookRatings.size
    val average = if (count>0)total.toDouble()/count else 0.0
    avgView.text="Average rating is: %.2f".format(average)
}

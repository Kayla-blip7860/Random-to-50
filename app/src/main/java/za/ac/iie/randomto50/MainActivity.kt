package za.ac.iie.randomto50

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    //Declaration of variables
    private var randomNumber: Int = 0
    private var guessNumber: EditText? = null
    private var responseTxt: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Initialisation of UI elements
        guessNumber = findViewById(R.id.guessBtn)
        responseTxt = findViewById(R.id.responseTxt)
        val btnGuess = findViewById<Button>(R.id.guessBtn)

        //OnClickListener event for Guess button
        btnGuess.setOnClickListener {
            compare()
        }

        //Initialise generate random number function generateRandomNumber()
    }

    //Function to generate random number
    private fun generateRandomNumber() {
        randomNumber = Random.nextInt(1, 50)
    }

    //Function to compare user input (guessed number)
    //with random number
    private fun compare() {
        val guessNumber = guessNumber?.text.toString().trim().toInt()

        if (guessNumber !in 1..50) {
            responseTxt?.text = "OUT OF RANGE! Please Enter Number From 1 to 50!"
        } else if (guessNumber == randomNumber) {
            responseTxt?.text = "GREAT! $guessNumber, is the correct guess!"
        } else if (guessNumber > randomNumber) {
            responseTxt?.text = "SORRY! Guess is too high!"
        } else {
            responseTxt?.text = "SORRY! Guess is too low!"
        }
    }
}



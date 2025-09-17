package com.example.labone

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    private val taskText = "Картельные good не допускают ситуации, при которой представители современных социальных резервов рассмотрены исключительно в разрезе маркетинговых и финансовых предпосылок."

    private var stringList: MutableList<String> = mutableListOf()

    private lateinit var textField: EditText
    private lateinit var button: Button
    private lateinit var addButton: Button
    private lateinit var textView: TextView

    private lateinit var userWords: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_activity)

        textView = findViewById(R.id.ourTextView)
        userWords = findViewById(R.id.textView3)
        textField = findViewById(R.id.editTextText)
        button = findViewById(R.id.button)
        addButton = findViewById(R.id.button2)

        button.setOnClickListener {
            view -> onButtonClick(view)
        }

        addButton.setOnClickListener {
                view -> onAddButtonClick(view)
        }

    }

    @SuppressLint("SetTextI18n")
    fun onAddButtonClick(view: View) {
        val value = textField.text.toString()

        userWords.text = userWords.text.toString() +  value + "\n"

        stringList.add(value)

        textField.setText("")
    }


    @SuppressLint("SetTextI18n")
    fun onButtonClick(view: View) {
        var completedText = ""

        val taskClass = Task(taskText)

        for (str in stringList) {
            val count = taskClass.completeTask(str)
            completedText = completedText + "Слово $str встречается $count раз \n"
        }

        textView.setText(completedText)

    }
}
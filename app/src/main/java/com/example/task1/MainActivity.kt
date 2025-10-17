package com.example.task1

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val outputView = findViewById<TextView>(R.id.textView)

        val savings = SavingsAccount("S101", "George G.")
        val vip = VIPAccount("V202", "Mariam A.")

        savings.deposit(1000.0)
        vip.deposit(1000.0)

        savings.withdraw(600.0)
        savings.withdraw(400.0)

        vip.withdraw(200.0)

        savings.printInfo()
        vip.printInfo()

        outputView.text = """
                Final Account Info
                Savings: ${savings.getBalance()}
                VIP: ${vip.getBalance()}
                """.trimIndent()
    }
}
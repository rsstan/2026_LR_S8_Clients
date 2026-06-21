package com.example.customerlist

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class CategoriesActivity : AppCompatActivity() {

    private val viewModel: CategoriesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_categories)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val regularEditText = findViewById<EditText>(R.id.regularCashbackEditText)
        val premiumEditText = findViewById<EditText>(R.id.premiumCashbackEditText)
        val vipEditText = findViewById<EditText>(R.id.vipCashbackEditText)
        val saveAllButton = findViewById<Button>(R.id.saveAllButton)

        viewModel.loadCategories()

        viewModel.categories.observe(this) { cats ->
            cats[ClientCategoryType.REGULAR]?.let { regularEditText.setText(it.cashback.toString()) }
            cats[ClientCategoryType.PREMIUM]?.let { premiumEditText.setText(it.cashback.toString()) }
            cats[ClientCategoryType.VIP]?.let { vipEditText.setText(it.cashback.toString()) }
        }

        saveAllButton.setOnClickListener {
            val regular = regularEditText.text.toString().toDoubleOrNull() ?: 0.0
            val premium = premiumEditText.text.toString().toDoubleOrNull() ?: 0.0
            val vip = vipEditText.text.toString().toDoubleOrNull() ?: 0.0
            viewModel.saveCategories(regular, premium, vip)
            setResult(RESULT_OK)
            finish()
        }
    }
}

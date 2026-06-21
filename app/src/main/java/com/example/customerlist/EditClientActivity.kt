package com.example.customerlist

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class EditClientActivity : AppCompatActivity() {

    private val viewModel: EditClientViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_client)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val nameEditText = findViewById<EditText>(R.id.nameEditText)
        val categorySpinner = findViewById<Spinner>(R.id.categorySpinner)
        val saveButton = findViewById<Button>(R.id.saveButton)

        val categoryTypes = ClientCategoryType.values().toList()
        val categoryAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            categoryTypes.map { it.name }
        )
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        categorySpinner.adapter = categoryAdapter

        val clientId = intent.getIntExtra("CLIENT_ID", -1)
        if (clientId != -1) viewModel.loadClient(clientId)

        viewModel.client.observe(this) { client ->
            client ?: return@observe
            nameEditText.setText(client.name)
            val index = categoryTypes.indexOf(client.category)
            if (index >= 0) categorySpinner.setSelection(index)
        }

        saveButton.setOnClickListener {
            val name = nameEditText.text.toString().trim()
            if (name.isNotEmpty()) {
                val selectedCategory = categoryTypes[categorySpinner.selectedItemPosition]
                viewModel.saveClient(name, selectedCategory)
                setResult(RESULT_OK)
                finish()
            }
        }
    }
}

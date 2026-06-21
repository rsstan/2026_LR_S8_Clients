package com.example.customerlist

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.customerlist.databinding.ActivityEditClientBinding
import com.example.customerlist.presentation.editclient.EditClientContract
import com.example.customerlist.presentation.editclient.EditClientViewModel
import kotlinx.coroutines.launch

class EditClientActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditClientBinding

    private val viewModel: EditClientViewModel by viewModels {
        (application as ClientsApplication).appContainer.editClientViewModelFactory
    }

    private val categoryTypes = ClientCategoryType.values().toList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditClientBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        setupSpinner()
        bindClicks()
        observeMvi()

        val clientId = intent.getIntExtra("CLIENT_ID", -1)
        if (clientId != -1) viewModel.accept(EditClientContract.Intent.Load(clientId))
    }

    private fun setupSpinner() {
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            categoryTypes.map { it.name }
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.categorySpinner.adapter = adapter
    }

    private fun bindClicks() {
        binding.saveButton.setOnClickListener {
            val name = binding.nameEditText.text.toString().trim()
            if (name.isNotEmpty()) {
                val category = categoryTypes[binding.categorySpinner.selectedItemPosition]
                viewModel.accept(EditClientContract.Intent.Save(name, category))
            }
        }
    }

    private fun observeMvi() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch { viewModel.state.collect(::render) }
                launch { viewModel.effect.collect(::handleEffect) }
            }
        }
    }

    private fun render(state: EditClientContract.State) {
        if (binding.nameEditText.text.toString() != state.name) {
            binding.nameEditText.setText(state.name)
        }
        val index = categoryTypes.indexOf(state.selectedCategory)
        if (index >= 0 && binding.categorySpinner.selectedItemPosition != index) {
            binding.categorySpinner.setSelection(index)
        }
    }

    private fun handleEffect(effect: EditClientContract.Effect) {
        when (effect) {
            EditClientContract.Effect.NavigateBack -> {
                setResult(RESULT_OK)
                finish()
            }
            is EditClientContract.Effect.ShowError -> {
                Toast.makeText(this, effect.message, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
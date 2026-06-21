package com.example.customerlist

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.customerlist.databinding.ActivityCategoriesBinding
import com.example.customerlist.presentation.categories.CategoriesContract
import com.example.customerlist.presentation.categories.CategoriesViewModel
import kotlinx.coroutines.launch

class CategoriesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCategoriesBinding

    private val viewModel: CategoriesViewModel by viewModels {
        (application as ClientsApplication).appContainer.categoriesViewModelFactory
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCategoriesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.saveAllButton.setOnClickListener {
            val regular = binding.regularCashbackEditText.text.toString().toDoubleOrNull() ?: 0.0
            val premium = binding.premiumCashbackEditText.text.toString().toDoubleOrNull() ?: 0.0
            val vip = binding.vipCashbackEditText.text.toString().toDoubleOrNull() ?: 0.0
            viewModel.accept(CategoriesContract.Intent.SaveAll(regular, premium, vip))
        }

        observeMvi()
    }

    private fun observeMvi() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch { viewModel.state.collect(::render) }
                launch { viewModel.effect.collect(::handleEffect) }
            }
        }
    }

    private fun render(state: CategoriesContract.State) {
        if (binding.regularCashbackEditText.text.toString() != state.regularCashback.toString()) {
            binding.regularCashbackEditText.setText(state.regularCashback.toString())
        }
        if (binding.premiumCashbackEditText.text.toString() != state.premiumCashback.toString()) {
            binding.premiumCashbackEditText.setText(state.premiumCashback.toString())
        }
        if (binding.vipCashbackEditText.text.toString() != state.vipCashback.toString()) {
            binding.vipCashbackEditText.setText(state.vipCashback.toString())
        }
    }

    private fun handleEffect(effect: CategoriesContract.Effect) {
        when (effect) {
            CategoriesContract.Effect.NavigateBack -> {
                setResult(RESULT_OK)
                finish()
            }
            is CategoriesContract.Effect.ShowMessage -> {
                Toast.makeText(this, effect.text, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
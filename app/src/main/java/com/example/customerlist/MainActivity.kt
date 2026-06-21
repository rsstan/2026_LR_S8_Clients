package com.example.customerlist

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.customerlist.databinding.ActivityMainBinding
import com.example.customerlist.presentation.clients.ClientsContract
import com.example.customerlist.presentation.clients.ClientsViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: ClientsAdapter

    private val viewModel: ClientsViewModel by viewModels {
        (application as ClientsApplication).appContainer.clientsViewModelFactory
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupDrawer()
        setupRecyclerView()
        observeMvi()
    }

    override fun onResume() {
        super.onResume()
        viewModel.accept(ClientsContract.Intent.Load)
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
    }

    private fun setupDrawer() {
        val toggle = ActionBarDrawerToggle(
            this, binding.drawerLayout, binding.toolbar,
            R.string.nav_open, R.string.nav_close
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        binding.navigationView.setNavigationItemSelectedListener { item ->
            binding.drawerLayout.closeDrawers()
            when (item.itemId) {
                R.id.nav_categories -> viewModel.accept(ClientsContract.Intent.CategoriesClicked)
            }
            true
        }
    }

    private fun setupRecyclerView() {
        adapter = ClientsAdapter { id ->
            viewModel.accept(ClientsContract.Intent.ClientClicked(id))
        }
        binding.clientsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.clientsRecyclerView.adapter = adapter
    }

    private fun observeMvi() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch { viewModel.state.collect(::render) }
                launch { viewModel.effect.collect(::handleEffect) }
            }
        }
    }

    private fun render(state: ClientsContract.State) {
        adapter.submitList(state.items)
    }

    private fun handleEffect(effect: ClientsContract.Effect) {
        when (effect) {
            is ClientsContract.Effect.NavigateToEditClient -> {
                val intent = Intent(this, EditClientActivity::class.java)
                intent.putExtra("CLIENT_ID", effect.id)
                startActivity(intent)
            }
            ClientsContract.Effect.NavigateToCategories -> {
                startActivity(Intent(this, CategoriesActivity::class.java))
            }
        }
    }
}
package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.Product
import com.example.myapplication.model.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductListViewModel: ViewModel() {
    private val _products = MutableStateFlow<List<Product>>(value = emptyList())

    val products: StateFlow<List<Product>> = _products.asStateFlow()
    init {
        loadProducts()
    }
    private fun loadProducts(){
        viewModelScope.launch {
            _products.value = ProductRepository.getProducts()
        }
    }


}


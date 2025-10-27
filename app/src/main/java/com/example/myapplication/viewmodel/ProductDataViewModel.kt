package com.example.myapplication.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.Product
import com.example.myapplication.model.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductDataViewModel(savedStateHandle: SavedStateHandle): ViewModel() {

    private val _product = MutableStateFlow<Product?>(value = null)
    val product: StateFlow<Product?> = _product.asStateFlow()

    init {
        val itemId: String? = savedStateHandle("itemId")

        if (itemId!= null){
            loadProduct(itemId)

        }

        private fun loadProduct(id:String){
            viewModelScope.launch {
                _product.value = ProductRepository.getProductBy(id)
            }
        }
    }

}
package com.example.myapplication.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ProductDataViewModel(savedStateHandle: SavedStateHandle): ViewModel() {

    private val _product = MutableStateFlow<Product?>(value = null)
    val product: StateFlow<Product?> = _product.asStateFlow()

    init {
        val itemId: String? = savedStateHandle("itemId")

        if (itemId!= null){
            loadProduct(itemId)

        }
    }

}
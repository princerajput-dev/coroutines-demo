package com.coroutinesdemo.presentation

import com.coroutinesdemo.HomeUiState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class HomeViewModel : ViewModel()
{
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()
    fun loadUser()
    {
        viewModelScope.launch {
            _uiState.value = HomeUiState(
                isLoading = true
            )
            delay(2000.milliseconds)

            _uiState.value  = HomeUiState(
                isLoading = false ,
                userName = "Krishna"
            )
        }
    }
}
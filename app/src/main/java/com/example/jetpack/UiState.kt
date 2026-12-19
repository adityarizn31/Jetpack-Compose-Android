package com.example.jetpack

sealed interface UiState {
    data object Loading : UiState

    data class Success(val message : String) : UiState

    data class Error(val message : String) : UiState

    data object Empty : UiState
}
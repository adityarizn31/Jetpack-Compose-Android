package com.example.jetpack.study_case.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class StudySessionViewModel : ViewModel() {

    private val _elapsedSeconds = MutableStateFlow(0)
    val elapsedSeconds: StateFlow<Int> = _elapsedSeconds.asStateFlow()

    private val _isRunning = MutableStateFlow(false)
    val isRunning: StateFlow<Boolean> = _isRunning.asStateFlow()

    private val _isFinished = MutableStateFlow(false)
    val isFinished: StateFlow<Boolean> = _isFinished.asStateFlow()

    fun startTimer() {
        if (_isRunning.value || _isFinished.value) return
        _isRunning.value = true

        viewModelScope.launch {
            while (_isRunning.value) {
                delay(1000)
                if (_isRunning.value) {
                    _elapsedSeconds.value++
                }
            }
        }
    }

    fun pauseTimer() {
        _isRunning.value = false
    }

    fun resumeTimer() {
        if (_isFinished.value) return
        _isRunning.value = true
        viewModelScope.launch {
            while (_isRunning.value) {
                delay(1000)
                if (_isRunning.value) {
                    _elapsedSeconds.value++
                }
            }
        }
    }

    fun finishTimer() {
        _isRunning.value = false
        _isFinished.value = true
    }

    fun resetTimer() {
        _isRunning.value = false
        _elapsedSeconds.value = 0
        _isFinished.value = false
    }
}
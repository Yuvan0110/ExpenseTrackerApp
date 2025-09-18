package com.example.expensetrackerapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetrackerapp.data.entities.Source
import com.example.expensetrackerapp.data.repository.SourceRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SourceViewModel(
    private val sourceRepository: SourceRepository
): ViewModel() {

    fun insertSource(source: Source) {
        viewModelScope.launch {
            sourceRepository.insertSource(source)
        }
    }

    fun updateSource(source: Source) {
        viewModelScope.launch {
            sourceRepository.updateSource(source)
        }
    }

    fun deleteSource(source: Source) {
        viewModelScope.launch {
            sourceRepository.deleteSource(source)
        }
    }

    fun getAllSources(): StateFlow<List<Source>> =
        sourceRepository.getAllSource().stateIn(
            viewModelScope, SharingStarted.Lazily, emptyList()
        )

}
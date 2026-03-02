package com.example.myapplication.ui.main

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.Repo
import com.example.myapplication.domain.GetReposUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RepoViewModel @Inject constructor(
    private val getReposUseCase: GetReposUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<RepoUiState>(RepoUiState.Empty)
    val uiState: StateFlow<RepoUiState> = _uiState
    private var currentPage = 1
    private val allRepos = mutableListOf<Repo>()
    fun loadRepos() {
        if (_uiState.value is RepoUiState.Loading) return

        _uiState.value = RepoUiState.Loading

        viewModelScope.launch {
            try {
                val newRepos = getReposUseCase(currentPage)
                if (newRepos.isNotEmpty()) {
                    allRepos.addAll(newRepos)
                    _uiState.value = RepoUiState.Success(allRepos)
                    currentPage++
                } else if (allRepos.isEmpty()) {
                    _uiState.value = RepoUiState.Empty
                }
            } catch (e: Exception) {
                Log.e("RepoViewModel", "Erreur réseau", e)
                _uiState.value = RepoUiState.Error("Erreur de connexion : ${e.message}")
            }
        }
    }
}

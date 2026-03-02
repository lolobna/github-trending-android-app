package com.example.myapplication.ui.main

import com.example.myapplication.data.model.Repo

sealed class RepoUiState {
    object Loading : RepoUiState()
    data class Success(val repos: List<Repo>) : RepoUiState()
    data class Error(val message: String) : RepoUiState()
    object Empty : RepoUiState()
}
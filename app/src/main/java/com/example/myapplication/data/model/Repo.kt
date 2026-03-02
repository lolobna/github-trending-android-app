package com.example.myapplication.data.model

data class Repo(
    val name: String,
    val description: String?,
    val stargazers_count: Int,
    val owner: Owner
)
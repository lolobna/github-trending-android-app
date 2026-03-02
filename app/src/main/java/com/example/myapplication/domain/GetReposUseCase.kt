package com.example.myapplication.domain

import com.example.myapplication.data.model.Repo
import com.example.myapplication.data.repository.RepoRepository
import javax.inject.Inject

class GetReposUseCase @Inject constructor(
    private val repository: RepoRepository
) {
    suspend operator fun invoke(page: Int): List<Repo> {
        return repository.getTrendingRepos(page)
    }

}

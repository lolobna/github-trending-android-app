package com.example.myapplication.data.remote

import com.example.myapplication.data.model.RepoResponse
import retrofit2.http.GET
import retrofit2.http.Query

import retrofit2.Response


interface GithubApi {
    @GET("search/repositories")
    suspend fun getTrendingRepos(
        @Query("q") query: String,
        @Query("sort") sort: String = "stars",
        @Query("order") order: String = "desc",
        @Query("page") page: Int = 1
    ): Response<RepoResponse>
}
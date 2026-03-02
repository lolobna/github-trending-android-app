package com.example.myapplication.data.repository

import com.example.myapplication.data.model.Repo
import com.example.myapplication.data.remote.GithubApi
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RepoRepository @Inject constructor(
    private val api: GithubApi
) {
    suspend fun getTrendingRepos(page: Int): List<Repo> {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_MONTH, -30)
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val date = dateFormat.format(cal.time)

        return try {
            val response = api.getTrendingRepos("created:>$date", page = page)
            if (response.isSuccessful) {
                response.body()?.items ?: emptyList()
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}

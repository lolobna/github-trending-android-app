package com.example.myapplication.ui.main.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.myapplication.R
import com.example.myapplication.data.model.Repo

class RepoAdapter(private var repos: MutableList<Repo>) : RecyclerView.Adapter<RepoAdapter.RepoViewHolder>() {

    class RepoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.repoName)
        val desc: TextView = itemView.findViewById(R.id.repoDesc)
        val stars: TextView = itemView.findViewById(R.id.repoStars)
        val owner: TextView = itemView.findViewById(R.id.repoOwner)
        val avatar: ImageView = itemView.findViewById(R.id.repoAvatar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RepoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_repo, parent, false)
        return RepoViewHolder(view)
    }

    override fun getItemCount() = repos.size

    override fun onBindViewHolder(holder: RepoViewHolder, position: Int) {
        val repo = repos[position]
        holder.name.text = repo.name
        holder.desc.text = repo.description ?: "No description"
        holder.stars.text = " ${repo.stargazers_count}"
        holder.owner.text = repo.owner.login
        
        // Utilisation de Coil pour l'avatar
        holder.avatar.load(repo.owner.avatar_url) {
            crossfade(true)
            placeholder(android.R.drawable.ic_menu_gallery)
            error(android.R.drawable.stat_notify_error)
        }
    }

    fun updateRepos(newRepos: List<Repo>) {
        this.repos = newRepos.toMutableList()
        notifyDataSetChanged()
    }
}
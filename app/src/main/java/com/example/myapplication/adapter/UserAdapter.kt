package com.example.myapplication.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.model.User

class UserAdapter :RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    private var users : List<User> = listOf()

    fun setUsers (list : List<User>){
        this.users = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_user, parent, false)
        return UserViewHolder(view)
    }

    override fun getItemCount(): Int {
        return users.size
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]
        holder.nameTv.text = user.name
        holder.emailTv.text = user.email
    }

    class UserViewHolder(view : View) : RecyclerView.ViewHolder(view){
        val nameTv: TextView = view.findViewById(R.id.itemUserNameText)
        val emailTv: TextView = view.findViewById(R.id.itemUserEmailText)
    }
}
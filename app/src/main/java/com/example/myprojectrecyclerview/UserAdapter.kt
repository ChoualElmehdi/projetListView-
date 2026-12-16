package com.example.myprojectrecyclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import de.hdodenhof.circleimageview.CircleImageView

class UserAdapter(private val userList: ArrayList<Users>) :
    RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val userImage: CircleImageView = itemView.findViewById(R.id.circleImageView)
        val username: TextView = itemView.findViewById(R.id.textView)
        val activation: TextView = itemView.findViewById(R.id.textView2)
        val postPhoto: ImageView = itemView.findViewById(R.id.imageView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.testcarde, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = userList[position]
        holder.userImage.setImageResource(user.profile)
        holder.username.text = user.nUser
        holder.activation.text = user.Activation
        holder.postPhoto.setImageResource(user.Ipost)
    }

    override fun getItemCount(): Int = userList.size
}

package com.example.myprojectrecyclerview

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivityUsers : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_users)

        val mRecyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        val lists = arrayListOf<Users>()
        lists.add(Users("Mehdi", "3 minute", R.drawable.image1, R.drawable.image2))
        lists.add(Users("Ahmed", "39 minute", R.drawable.image2, R.drawable.image1))
        lists.add(Users("Ali", "4 minute", R.drawable.image1, R.drawable.image2))
        lists.add(Users("Anouar", "14 minute", R.drawable.image1, R.drawable.image1))

        mRecyclerView.layoutManager = LinearLayoutManager(this)
        val adapter = UserAdapter(lists)
        mRecyclerView.adapter = adapter
    }
}

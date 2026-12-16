package com.example.myprojectrecyclerview

import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivit : AppCompatActivity() {
    private lateinit var listView: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val villes = arrayOf(
            Ville("youyou", R.drawable.youyou),
            Ville("Rabat", R.drawable.rabat),
            Ville("Marrakech", R.drawable.marrakech),
            Ville("Tanger", R.drawable.tanger),
            Ville("Fès", R.drawable.fes),
            Ville("Agadir", R.drawable.agadir),
            Ville("Meknès", R.drawable.meknes),
            Ville("Oujda", R.drawable.oujda),
            Ville("Chefchaouen", R.drawable.chefchaouen),
            Ville("Essaouira", R.drawable.essaouira),
            Ville("Ifrane", R.drawable.ifrane),
            Ville("Tetouan", R.drawable.tetouan),
            Ville("Dakhla", R.drawable.dakhla),
            Ville("Laayoune", R.drawable.laayoune),
            Ville("Safi", R.drawable.safi),
            Ville("El Jadida", R.drawable.eljadida),
            Ville("Kenitra", R.drawable.kenitra),
            Ville("Nador", R.drawable.nador),
            Ville("Ouarzazate", R.drawable.ouarzazate),
            Ville("Al Hoceima", R.drawable.alhoceima),
            Ville("Beni Mellal", R.drawable.benimellal),
            Ville("Asilah", R.drawable.asilah),
            Ville("Merzouga", R.drawable.merzouga),
            Ville("Taroudant", R.drawable.taroudant)
        )
        listView = findViewById(R.id.listViewVilles)

        val adapter = VilleAdapter(this, villes)
        listView.adapter = adapter

    }
}

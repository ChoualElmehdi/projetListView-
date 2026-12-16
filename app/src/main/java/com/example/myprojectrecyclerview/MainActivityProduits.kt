package com.example.myprojectrecyclerview

import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivityProduits : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_produits)

        val listViewn = findViewById<ListView>(R.id.listViewProduits)

        val list = arrayListOf<Produits>()
        list.add(
            Produits(R.drawable.fluke_117,"Flak117","323,10 €"))
        list.add(
            Produits(R.drawable.launch,"Launch X431","345,99 €"))

        list.add(
            Produits(R.drawable.hakko,"Hakko FX-888D","103,31 €")
        )
        list.add(
                    Produits(R.drawable.rigol,"Rigol DS1054Z","592,80 $")
        )
        list.add(
            Produits(R.drawable.fluke_117,"Flak117","323,10 €"))
        list.add(
            Produits(R.drawable.hakko,"Hakko FX-888D","103,31 €")
        )
        list.add(
            Produits(R.drawable.launch,"Launch X431","345,99 €"))
        list.add(
            Produits(R.drawable.hakko,"Hakko FX-888D","103,31 €")
        )
        list.add(
            Produits(R.drawable.rigol,"Rigol DS1054Z","592,80 $")
        )
        list.add(
            Produits(R.drawable.fluke_117,"Flak117","323,10 €"))

        val adapter = ProduitsAdapter(list)
        listViewn.adapter=adapter

    }
}
package com.example.myprojectrecyclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class ProduitsAdapter(
    private val produitsList: ArrayList<Produits>
) : BaseAdapter() {

    override fun getCount(): Int {
        return produitsList.size
    }

    override fun getItem(position: Int): Produits {
        return produitsList[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(parent.context).inflate(
            R.layout.item_produit, parent, false
        )

        val imgProduit = view.findViewById<ImageView>(R.id.imgProduit)
        val txtNomProduit = view.findViewById<TextView>(R.id.txtNomProduit)
        val txtPrixProduit = view.findViewById<TextView>(R.id.txtPrixProduit)

        val produit = produitsList[position]
        imgProduit.setImageResource(produit.img)
        txtNomProduit.text = produit.Nproduit
        txtPrixProduit.text = produit.prix

        return view
    }
}

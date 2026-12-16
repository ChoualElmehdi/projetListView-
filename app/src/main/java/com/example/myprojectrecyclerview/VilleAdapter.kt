package com.example.myprojectrecyclerview

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class VilleAdapter(
    private val context: Context,
    private val villes: Array<Ville>
) : BaseAdapter() {

    override fun getCount(): Int {
        return villes.size
    }

    override fun getItem(position: Int): Ville {
        return villes[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(
            R.layout.item_ville, parent, false
        )

        val image = view.findViewById<ImageView>(R.id.imageVille)
        val nom = view.findViewById<TextView>(R.id.nomVille)

        val ville = villes[position]
        image.setImageResource(ville.imageResId)
        nom.text = ville.nom

        return view
    }
}

package edu.unikom.assessmentform.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.google.android.material.card.MaterialCardView
import edu.unikom.assessmentform.R

class CardDropdownAdapter(
    private val context: Context,
    private val items: List<String>
) : BaseAdapter() {

    private var selectedPosition = -1

    fun setSelectedPosition(position: Int) {
        selectedPosition = position
        notifyDataSetChanged()
    }

    override fun getCount(): Int = items.size

    override fun getItem(position: Int): String = items[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_dropdown_card, parent, false)

        val card = view.findViewById<MaterialCardView>(R.id.cardItem)
        val textView = view.findViewById<TextView>(R.id.tvItemText)

        textView.text = items[position]

        if (position == selectedPosition) {
            // Saat dipilih, border dan teks berwarna primary
            card.strokeColor = ContextCompat.getColor(context, R.color.colorPrimary)
            textView.setTextColor(ContextCompat.getColor(context, R.color.colorPrimary))
        } else {
            // Saat tidak dipilih, border dan teks berwarna netral
            card.strokeColor = ContextCompat.getColor(context, R.color.colorOutline)
            textView.setTextColor(ContextCompat.getColor(context, R.color.colorOnSurface))
        }

        return view
    }
}
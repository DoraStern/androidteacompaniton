package hr.ferit.dorastern.tea

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat.startActivity
import androidx.fragment.app.FragmentTransaction
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide


class TeaAdapter (val items: ArrayList<TeaData>, val fragmentTransaction: FragmentTransaction?): RecyclerView.Adapter<TeaAdapter.MyViewHolder>(){


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.recycler_item, parent, false)
        return MyViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            val currentItem:TeaData= items[position]
        holder.teaName.setText(currentItem.name)
        holder.teaType.setText(currentItem.type)
        holder.teaDescription.setText(currentItem.description)
        holder.teaComment.setText(currentItem.comment)

        holder.editButton.setOnClickListener{
            val sendBundle= Bundle()
            sendBundle.putString("id", currentItem.id)

            holder.editFragment.arguments=sendBundle
            fragmentTransaction?.replace(R.id.fragmentMain,holder.editFragment)
            fragmentTransaction?.commit()

        }

        holder.deleteButton.setOnClickListener{

        }

    }

    override fun getItemCount(): Int {
        return items.size
    }

    fun removeItem(index: Int) {
        items.removeAt(index)
        notifyItemRemoved(index)
        notifyItemRangeChanged(index, items.size)
    }

    class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

         val teaImage= itemView.findViewById<ImageView>(R.id.teaImage)
         val teaName=itemView.findViewById<TextView>(R.id.teaName)
         val teaType= itemView.findViewById<TextView>(R.id.teaType)
         val teaDescription= itemView.findViewById<TextView>(R.id.teaDescription)
         val teaComment= itemView.findViewById<TextView>(R.id.teaComment)

        val id: String?="null"

        val editFragment= FirstFragment()
        val editButton= itemView.findViewById<ImageButton>(R.id.editButton)
        val deleteButton= itemView.findViewById<ImageButton>(R.id.deleteButton)
    }



}


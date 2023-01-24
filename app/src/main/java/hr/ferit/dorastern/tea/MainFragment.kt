package hr.ferit.dorastern.tea

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.PopupMenu
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.FragmentTransaction
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore
import android.view.MenuItem
import android.widget.TextView
import androidx.core.view.isVisible


class MainFragment : Fragment() {
    private  lateinit var searchList: RecyclerView
    private lateinit var oglist: ArrayList<TeaData>
   private  lateinit var db : FirebaseFirestore

    private lateinit var myadapter: TeaAdapter


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        oglist = arrayListOf<TeaData>()
        val view=inflater.inflate(R.layout.fragment_main, container, false)

        db= FirebaseFirestore.getInstance()


        val searchButton= view.findViewById<ImageButton>(R.id.searchButton)
        val editFragment= FirstFragment()
        val addButton= view.findViewById<ImageButton>(R.id.addTeaButton)
        searchList=view.findViewById(R.id.teaList)
        val filterButton= view.findViewById<ImageButton>(R.id.filterButton)
        var xButton= view.findViewById<ImageButton>(R.id.xButton)
        //xButton.visibility= View.INVISIBLE

        val popup = PopupMenu(requireContext(), filterButton)
        popup.inflate(R.menu.filter_menu_options)




        filterButton.setOnClickListener{
            popup.show()
        }

        val searchText= view.findViewById<EditText>(R.id.searchText)

        val fragmentTransaction: FragmentTransaction? =
            activity?.supportFragmentManager?.beginTransaction()


        myadapter=TeaAdapter(oglist, fragmentTransaction)

        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.option1 -> {
                    oglist.sortBy { it.name  }
                    true

                }
                R.id.option2 -> {
                    oglist.sortBy { it.type }
                    true
                }
                else -> false
            }
        }

        addButton?.setOnClickListener{


            editFragment.arguments = Bundle()
            fragmentTransaction?.replace(R.id.fragmentMain, editFragment)
            fragmentTransaction?.commit()
        }

        db.collection("TeaDetails").get().addOnSuccessListener {

                result ->
            oglist= ArrayList()
            for(data in result.documents)
            {
                val tea= data.toObject(TeaData::class.java)
                if(tea != null){
                    tea.id= data.id
                    oglist.add(tea)
                }
            }

            myadapter=TeaAdapter(oglist, fragmentTransaction)

            searchList.adapter= myadapter

        }

        searchList.layoutManager = LinearLayoutManager(this.context)
        searchList.setHasFixedSize(true)



            xButton.setOnClickListener{
                searchText.setText("")
                myadapter.restoreList()

        }
        searchButton?.setOnClickListener{
            if(searchText.text.isNotEmpty()) {
                myadapter.filterItems(searchText.text.toString())
            }
            else{
                myadapter.restoreList()
            }

        }





        return view
    }

}


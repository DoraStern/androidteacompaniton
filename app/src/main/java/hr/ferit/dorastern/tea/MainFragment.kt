package hr.ferit.dorastern.tea

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.FragmentTransaction
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore


class MainFragment : Fragment() {
    private  lateinit var searchList: RecyclerView
    private lateinit var list: ArrayList<TeaData>
   private  lateinit var db : FirebaseFirestore
    
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view=inflater.inflate(R.layout.fragment_main, container, false)

        val searchButton= view.findViewById<ImageButton>(R.id.searchButton)
        val editFragment= FirstFragment()
        val addButton= view.findViewById<ImageButton>(R.id.addTeaButton)
        searchList=view.findViewById(R.id.teaList)



        val deleateButton= view.findViewById<ImageButton>(R.id.deleteButton)

        val fragmentTransaction: FragmentTransaction? =
            activity?.supportFragmentManager?.beginTransaction()



        addButton?.setOnClickListener{


            editFragment.arguments = Bundle()
            fragmentTransaction?.replace(R.id.fragmentMain, editFragment)
            fragmentTransaction?.commit()
        }


       // FirebaseAuth.getInstance().signInAnonymously()
       db= FirebaseFirestore.getInstance()


        searchList.layoutManager= LinearLayoutManager(this.context)
        searchList.setHasFixedSize(true)

        db.collection("TeaDetails").get().addOnSuccessListener {

                result ->
            list= ArrayList()
            for(data in result.documents)
            {
                val tea= data.toObject(TeaData::class.java)
                if(tea != null){
                    tea.id= data.id
                    list.add(tea)
                }
            }

            searchList.adapter= TeaAdapter(list, fragmentTransaction)


        }



        return view
    }






}


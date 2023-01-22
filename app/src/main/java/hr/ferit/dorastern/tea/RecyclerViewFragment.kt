package hr.ferit.dorastern.tea

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"


class RecyclerViewFragment : Fragment(){
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    //val db = Firebase.firestore
    private lateinit var recyclerAdapter: TeaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


    }
/*
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view=inflater.inflate(R.layout.fragment_recycler_view, container, false)
        val recyclerView = view.findViewById<RecyclerView>(R.id.teaList)
        db.collection("TeaDetails")
            .get()
            .addOnSuccessListener { result ->
                val teaList= ArrayList<TeaData>()
                for(data in result.documents){
                    val tea= data.toObject(TeaData::class.java)
                    if(tea != null){
                        tea.id= data.id
                        teaList.add(tea)
                    }
                }

                recyclerAdapter= TeaAdapter(teaList, R.id.)
                recyclerView.apply {
                    layoutManager=LinearLayoutManager(this@RecyclerViewFragment.context)
                    adapter = recyclerAdapter

                }
            }

            .addOnFailureListener { exception ->
                Log.w("MainFragment", "Error getting documents.", exception)
            }

        return view
    }



    override fun onItemButtonClick(index: Int, tea: TeaData, clickType: ItemClickType) {
        if(clickType==ItemClickType.EDIT){
            db.collection("TeaDetails")
                .document(tea.id)
                .set(tea)
        }
        else if(clickType== ItemClickType.REMOVE){
            recyclerAdapter.removeItem(index)
            db.collection("TeaDetails")
                .document(tea.id)
                .delete()

        }
    }*/
}
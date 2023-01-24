package hr.ferit.dorastern.tea


import android.app.DatePickerDialog
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.provider.MediaStore
import android.text.InputType
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AlertDialog

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentTransaction
import com.bumptech.glide.Glide
import com.google.firebase.firestore.FirebaseFirestore
import java.text.SimpleDateFormat
import java.util.*


/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class FirstFragment : Fragment() {

    private val GALLERY_REQUEST_CODE=0
    private val CAMERA_REQUEST_CODE=1
    // This property is only valid between onCreateView and
    // onDestroyView.
    private lateinit var dateText: TextView
    private val dateFormat = SimpleDateFormat("dd.MM.yyyy.", Locale.getDefault())
    lateinit var db: FirebaseFirestore

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view=inflater.inflate(R.layout.fragment_first, container, false)

        val teaID= arguments?.getString("id")

        val imageView=view.findViewById<ImageView>(R.id.imageDetail)

        val imageUrl= view.findViewById<EditText>(R.id.imageSetup)

        val teaName= view.findViewById<EditText>(R.id.nameSetup)
        val teaType= view.findViewById<EditText>(R.id.typeSetup)
        val teaDescription=  view.findViewById<EditText>(R.id.descriptionSetup)
        val teaComment= view.findViewById<EditText>(R.id.commentSetup)
        val teaRating= view.findViewById<RatingBar>(R.id.ratingDetail)
        val dateBtn=view.findViewById<Button>(R.id.dateSetup)

         dateText= view.findViewById(R.id.DateAdded)


        val popup = PopupMenu(requireContext(), teaType)
        popup.inflate(R.menu.tea_type_menu)

//set tea type
        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.editOption -> {
                    teaType.setText(item.title.toString())
                    true

                }
                R.id.deleteOption -> {
                    teaType.setText(item.title.toString())
                    true
                }
                R.id.option3 -> {
                    teaType.setText(item.title.toString())
                    true

                }
                R.id.option4 -> {
                    teaType.setText(item.title.toString())
                    true
                }
                R.id.option5 -> {
                    teaType.setText(item.title.toString())
                    true

                }
                R.id.option6 -> {
                    teaType.setText(item.title.toString())
                    true
                }
                R.id.option7 -> {
                    teaType.setText(item.title.toString())
                    true

                }

                else -> false

            }
        }

        teaType.setOnClickListener{
            popup.show()
        }


//set date
        dateBtn.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(requireContext(),
                DatePickerDialog.OnDateSetListener { _, selectedYear, selectedMonth, selectedDay ->
                    val selectedDate = Calendar.getInstance()
                    selectedDate.set(selectedYear, selectedMonth, selectedDay)
                    dateText.text = dateFormat.format(selectedDate.time)
                }, year, month, day)
            datePickerDialog.show()


        }
       // val dateAdded= binding.DateAdded
        db= FirebaseFirestore.getInstance()



        if(teaID != null){
            db.collection("TeaDetails").document(teaID).get().addOnSuccessListener { Tea ->

                if(Tea.exists()){
                    val tea= Tea.toObject(TeaData::class.java)

                    teaName.setText(tea?.name.toString())
                    teaType.setText(tea?.type.toString())
                    teaDescription.setText(tea?.description.toString())
                    teaComment.setText(tea?.comment.toString())
                    teaRating.rating = tea?.rating?.toFloat() ?: 0.0f
                    dateText.setText(tea?.date.toString())
                    imageUrl.setText(tea?.imageUrl.toString())

                    Glide.with(this)
                        .load(tea?.imageUrl)
                        .placeholder(R.drawable.placeholder)
                        .into(imageView)
                }
            }
        }



        fun getTea(): TeaData{
            val tea=TeaData()

            tea.imageUrl= imageUrl.text.toString()
            tea.name=teaName.text.toString()
            tea.type=teaType.text.toString()
            tea.description=teaDescription.text.toString()
            tea.comment= teaComment.text.toString()
            tea.rating= teaRating.rating.toDouble()
            tea.date= dateText.text.toString()


            return tea
        }

        fun saveTea(){

            val tea= getTea()

            val teaMap= hashMapOf(
                "name" to tea.name,
                "type" to tea.type,
                "description" to tea.description,
                "comment" to tea.comment,
                "imageUrl" to tea.imageUrl,
                "rating" to tea.rating,
                "date" to tea.date,

                )

            if (teaID != null){
                db.collection("TeaDetails").document(teaID)
                    .set(teaMap)
                    .addOnSuccessListener { Log.d("tag","DocumentSnapshot successfully written!") }
                    .addOnFailureListener{e -> Log.w("tag", "Error writing document", e)}
            }
            else{
                db.collection("TeaDetails").add(teaMap)
            }
        }

        val nextButton= view.findViewById<ImageButton>(R.id.saveButton)
        nextButton.setOnClickListener {
            saveTea()
            val bundle = Bundle()
            bundle.putString("id", teaID)

            val fragment = SecondFragment()
            fragment.arguments= bundle

            val fragmentTransaction: FragmentTransaction? = activity?.supportFragmentManager?.beginTransaction()
            fragmentTransaction?.replace(this.id, fragment)
            fragmentTransaction?.commit()

        }
        val backButton= view.findViewById<ImageButton>(R.id.backButton)
        backButton.setOnClickListener{

            val mainFragment= MainFragment()
            val fragmentTransaction: FragmentTransaction? = activity?.supportFragmentManager?.beginTransaction()
            fragmentTransaction?.replace(this.id, mainFragment)
            fragmentTransaction?.commit()
        }
        return view
    }
}
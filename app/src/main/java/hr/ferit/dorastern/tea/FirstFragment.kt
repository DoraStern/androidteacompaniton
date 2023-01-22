package hr.ferit.dorastern.tea


import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.provider.MediaStore
import android.text.InputType
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.RatingBar
import androidx.appcompat.app.AlertDialog

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentTransaction
import com.google.firebase.firestore.FirebaseFirestore


/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class FirstFragment : Fragment() {

    private val GALLERY_REQUEST_CODE=0
    private val CAMERA_REQUEST_CODE=1
    // This property is only valid between onCreateView and
    // onDestroyView.

    lateinit var db: FirebaseFirestore

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {



        val view=inflater.inflate(R.layout.fragment_first, container, false)


        val teaID= arguments?.getString("id")

        val imageUrl= view.findViewById<ImageView>(R.id.teaImageSetup)
        val teaName= view.findViewById<EditText>(R.id.nameSetup)
        val teaType= view.findViewById<EditText>(R.id.typeSetup)
        val teaDescription=  view.findViewById<EditText>(R.id.descriptionSetup)
        val teaComment= view.findViewById<EditText>(R.id.commentSetup)
        val teaRating= view.findViewById<RatingBar>(R.id.ratingBarSetup)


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

                }
            }


        }

        fun getTea(): TeaData{
            val tea=TeaData()

            tea.imageUrl= teaName.text.toString()
            tea.name=teaName.text.toString()
            tea.type=teaType.text.toString()
            tea.description=teaDescription.text.toString()
            tea.comment= teaComment.text.toString()
            //tea.ingerdients=
            tea.rating= teaRating.rating.toDouble()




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


        val nextButton= view.findViewById<Button>(R.id.button_first)
        nextButton.setOnClickListener {
            saveTea()

            val bundle = Bundle()

            bundle.putString("teaName", teaName.text.toString())
            bundle.putString("teaType", teaType.text.toString())
            bundle.putString("teaDescription", teaDescription.text.toString() )
            bundle.putString("teaComment", teaComment.text.toString() )
            bundle.putString("teaDescription", teaDescription.text.toString() )
            bundle.putFloat("teaRating", teaRating.rating)
            //bundle.putString("dateAdded", dateAdded.text.toString())


            val fragment = SecondFragment()
            fragment.arguments= bundle

            val fragmentTransaction: FragmentTransaction? = activity?.supportFragmentManager?.beginTransaction()
            fragmentTransaction?.replace(this.id, fragment)
            fragmentTransaction?.commit()

        }






        return view

    }


    private fun showPictureDialog() {
        val pictureDialog = AlertDialog.Builder(requireContext())
        pictureDialog.setTitle("Select Action")
        val pictureDialogItems = arrayOf("Select photo from gallery", "Capture photo from camera", "Input url")
        pictureDialog.setItems(pictureDialogItems
        ) { _, which ->
            when (which) {
                0 -> choosePhotoFromGallary()
               // 1 -> takePhotoFromCamera()
                1 -> inputUrl()
            }
        }
        pictureDialog.show()
    }
    private fun choosePhotoFromGallary() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        intent.type = "image/*"
       startActivityForResult(intent, GALLERY_REQUEST_CODE)
    }

    /*private fun takePhotoFromCamera() {
        Intent(MediaStore.ACTION_IMAGE_CAPTURE).also { takePictureIntent ->
            takePictureIntent.resolveActivity(activity?.packageManager)?.also {
                startActivityForResult(takePictureIntent, CAMERA_REQUEST_CODE)
            }
        }
    }*/
    private fun inputUrl() {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Enter Image URL")

        // Set up the input
        val input = EditText(requireContext())
        // Specify the type of input expected
        input.inputType = InputType.TYPE_CLASS_TEXT

        builder.setView(input)

        // Set up the buttons
        builder.setPositiveButton("OK", DialogInterface.OnClickListener { _, _ ->
            val imageUrl = input.text.toString()
        })
    }




}
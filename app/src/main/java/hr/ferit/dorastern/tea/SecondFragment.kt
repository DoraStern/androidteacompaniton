package hr.ferit.dorastern.tea

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.fragment.app.FragmentTransaction
import hr.ferit.dorastern.tea.databinding.FragmentSecondBinding


class SecondFragment : Fragment(){



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view =inflater.inflate(R.layout.fragment_second, container, false)

        val bundle = requireArguments()
       var teaImage= view.findViewById<ImageView>(R.id.imageDetail)

        val teaName= view.findViewById<TextView>(R.id.NameDetail)
            teaName.text= bundle.getString("teaName")
        val teaType= view.findViewById<TextView>(R.id.typeDetail)
            teaType.text= bundle.getString("teaType")
        val teaDescription= view.findViewById<TextView>(R.id.descriptionDetail)
            teaDescription.text= bundle.getString("teaDescription")
        val teaComment= view.findViewById<TextView>(R.id.commentDetail)
            teaComment.text= bundle.getString("teaComment")
       val teaRating= view.findViewById<RatingBar>(R.id.ratingDetail)


        teaRating.setIsIndicator(true)
        teaRating.rating = (bundle.getFloat("teaRating"))


       // binding.dateDetail.text= bundle.getString("teaDate")

        view.findViewById<Button>(R.id.exitButton).setOnClickListener{
            val fragmentTransaction: FragmentTransaction? = activity?.supportFragmentManager?.beginTransaction()
            fragmentTransaction?.replace(this.id, MainFragment())
            fragmentTransaction?.commit()
        }

        /*
        Glide.with(this)
            .load("https://www.example.com/image.jpg")
            .error(R.drawable.ic_error)
            .placeholder(R.drawable.ic_placeholder)
            .into()*/

        return view

    }


}
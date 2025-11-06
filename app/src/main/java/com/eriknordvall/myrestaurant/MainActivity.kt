package com.eriknordvall.myrestaurant

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.ImageView
import com.google.android.material.button.MaterialButtonToggleGroup

class MainActivity : AppCompatActivity() {

    private lateinit var toggleButton: MaterialButtonToggleGroup

    private lateinit var dish1ImageView: ImageView
    private lateinit var dish2ImageView: ImageView
    private lateinit var dish3ImageView: ImageView

    private lateinit var dish1TitleTextView: TextView
    private lateinit var dish2TitleTextView: TextView
    private lateinit var dish3TitleTextView: TextView

    private lateinit var dish1DescriptionTextView: TextView
    private lateinit var dish2DescriptionTextView: TextView
    private lateinit var dish3DescriptionTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dish1ImageView = findViewById(R.id.image_dish1)
        dish2ImageView = findViewById(R.id.image_dish2)
        dish3ImageView = findViewById(R.id.image_dish3)

        dish1TitleTextView = findViewById(R.id.title_dish1)
        dish2TitleTextView = findViewById(R.id.title_dish2)
        dish3TitleTextView = findViewById(R.id.title_dish3)

        dish1DescriptionTextView = findViewById(R.id.description_dish1)
        dish2DescriptionTextView = findViewById(R.id.description_dish2)
        dish3DescriptionTextView = findViewById(R.id.description_dish3)

        toggleButton = findViewById(R.id.toggleButton)
        toggleButton.isSingleSelection = true
        toggleButton.isSelectionRequired = true
        toggleButton.check(R.id.button1)
        buttonPressed(R.id.button1)

        toggleButton.addOnButtonCheckedListener { _: MaterialButtonToggleGroup?, checkedId: Int, isChecked: Boolean ->
            if (isChecked) {
                buttonPressed(checkedId)
            }
        }
    }

    fun buttonPressed(checkedId: Int) {

        when (checkedId) {
            R.id.button1 -> {
                dish1ImageView.setImageResource(R.drawable.citrus_cured_salmon_rose)
                dish1TitleTextView.text = getString(R.string.starter1_title)
                dish1DescriptionTextView.text = getString(R.string.starter1_description)

                dish2ImageView.setImageResource(R.drawable.truffle_cauliflower_veloute)
                dish2TitleTextView.text = getString(R.string.starter2_title)
                dish2DescriptionTextView.text = getString(R.string.starter2_description)

                dish3ImageView.setImageResource(R.drawable.caramelized_fig_and_goat_cheese_tartlet)
                dish3TitleTextView.text = getString(R.string.starter3_title)
                dish3DescriptionTextView.text = getString(R.string.starter3_description)

            }
            R.id.button2 -> {
                dish1ImageView.setImageResource(R.drawable.rosemary_smoked_lamb_saddle)
                dish1TitleTextView.text = getString(R.string.main_dish1_title)
                dish1DescriptionTextView.text = getString(R.string.main_dish1_description)

                dish2ImageView.setImageResource(R.drawable.glacier_cod_a_la_citron)
                dish2TitleTextView.text = getString(R.string.main_dish2_title)
                dish2DescriptionTextView.text = getString(R.string.main_dish2_description)

                dish3ImageView.setImageResource(R.drawable.wild_mushroom_mille_feuille)
                dish3TitleTextView.text = getString(R.string.main_dish3_title)
                dish3DescriptionTextView.text = getString(R.string.main_dish3_description)

            }
            R.id.button3 -> {
                dish1ImageView.setImageResource(R.drawable.midnight_chocolate_sphere)
                dish1TitleTextView.text = getString(R.string.dessert1_title)
                dish1DescriptionTextView.text = getString(R.string.dessert1_description)

                dish2ImageView.setImageResource(R.drawable.lemon_verbena_cloud)
                dish2TitleTextView.text = getString(R.string.dessert2_title)
                dish2DescriptionTextView.text = getString(R.string.dessert2_description)

                dish3ImageView.setImageResource(R.drawable.poached_pear_opera)
                dish3TitleTextView.text = getString(R.string.dessert3_title)
                dish3DescriptionTextView.text = getString(R.string.dessert3_description)
            }
        }
    }
}
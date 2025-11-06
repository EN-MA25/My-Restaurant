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
//        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }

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

        toggleButton.addOnButtonCheckedListener { group: MaterialButtonToggleGroup?, checkedId: Int, isChecked: Boolean ->
            if (isChecked) {
                buttonPressed(checkedId)


            }

        }

    }

    fun buttonPressed(checkedId: Int) {


        when (checkedId) {
            R.id.button1 -> {
                dish1ImageView.setImageResource(R.drawable.citrus_cured_salmon_rose)
                dish1TitleTextView.text = "Citrus-Cured Salmon Rose"
                dish1DescriptionTextView.text = "Delicate ribbons of house-cured salmon shaped into a rose, served with yuzu crème fraîche, pickled fennel, and dill oil.\n"

                dish2ImageView.setImageResource(R.drawable.truffle_cauliflower_veloute)
                dish2TitleTextView.text = "Truffle Cauliflower Velouté"
                dish2DescriptionTextView.text = "A silky cauliflower soup finished with black-truffle espuma, toasted hazelnuts, and a drizzle of chive oil."

                dish3ImageView.setImageResource(R.drawable.caramelized_fig_and_goat_cheese_tartlet)
                dish3TitleTextView.text = "Caramelized Fig & Goat Cheese Tartlet"
                dish3DescriptionTextView.text = "Warm, flaky tartlet filled with whipped goat cheese, topped with roasted figs, micro-thyme, and a balsamic reduction."

            }
            R.id.button2 -> {
                dish1ImageView.setImageResource(R.drawable.rosemary_smoked_lamb_saddle)
                dish1TitleTextView.text = "Rosemary-Smoked Lamb Saddle"
                dish1DescriptionTextView.text = "Tender lamb saddle roasted on the bone, served with parsnip purée, charred baby carrots, and a rosemary–red wine jus."

                dish2ImageView.setImageResource(R.drawable.glacier_cod_a_la_citron)
                dish2TitleTextView.text = "Glacier Cod à la Citron"
                dish2DescriptionTextView.text = "Pan-seared cod with a crisp skin, complemented by champagne–lemon beurre blanc, sea asparagus, and saffron potatoes."

                dish3ImageView.setImageResource(R.drawable.wild_mushroom_mille_feuille)
                dish3TitleTextView.text = "Wild Mushroom Mille-Feuille"
                dish3DescriptionTextView.text = "Layers of crisp puff pastry filled with caramelized onions, chanterelles, and truffle cream, finished with grilled asparagus and herb oil."

            }
            R.id.button3 -> {
                dish1ImageView.setImageResource(R.drawable.midnight_chocolate_sphere)
                dish1TitleTextView.text = "Midnight Chocolate Sphere"
                dish1DescriptionTextView.text = "A warm caramel sauce is poured tableside over a dark-chocolate sphere, revealing a core of hazelnut praline mousse and raspberry compote."

                dish2ImageView.setImageResource(R.drawable.lemon_verbena_cloud)
                dish2TitleTextView.text = "Lemon Verbena Cloud"
                dish2DescriptionTextView.text = "A light lemon-verbena mousse atop almond sponge, served with candied citrus peel and a chilled basil-lime granita."

                dish3ImageView.setImageResource(R.drawable.poached_pear_opera)
                dish3TitleTextView.text = "Poached Pear Opera"
                dish3DescriptionTextView.text = "Vanilla-poached pear layered with almond dacquoise, silky vanilla cream, and espresso glaze, finished with gold-dust cocoa nibs."
            }

        }
    }
}
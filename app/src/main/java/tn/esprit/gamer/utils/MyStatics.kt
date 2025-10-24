package tn.esprit.gamer.utils

import android.content.Context
import android.view.View
import android.view.inputmethod.InputMethodManager
import tn.esprit.gamer.R
import tn.esprit.gamer.model.News
import tn.esprit.gamer.model.Product

const val OTP_EMAIL = "OTP_EMAIL"
const val OTP_MOBILE = "OTP_MOBILE"

class MyStatics {

    companion object{
        fun hideKeyboard(context: Context, view: View) {
            val inputMethodManager = context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            inputMethodManager.hideSoftInputFromWindow(view.windowToken, 0)
        }

        fun getListNews(context: Context) : MutableList<News> {
            return mutableListOf<News>(
                News(1, R.drawable.top10, context.getString(R.string.title1) , context.getString(R.string.description1)),
                News(2, R.drawable.zelda, context.getString(R.string.title2) ,"uvuy"),
            )
        }

        fun getListProducts(context: Context) : MutableList<Product> {
            return mutableListOf<Product>(
                Product(1, R.drawable.reddead, context.getString(R.string.product1) ,"PS4 Games",70.0f),
                Product(2, R.drawable.grand, context.getString(R.string.product2) ,"PS4 Games",30.0f),
                Product(3, R.drawable.zelda, context.getString(R.string.product3) ,"Nintendo Switch",90.0f),
                Product(4, R.drawable.godofwar, context.getString(R.string.product4) ,"ibuyut",30.0f),
            )
        }
    }
}
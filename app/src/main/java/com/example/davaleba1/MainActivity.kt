package com.example.davaleba1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.davaleba1.fragments.ProductSelectionFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Only load the first fragment on fresh launch, not on rotation
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ProductSelectionFragment())
                .commit()
        }
    }
}

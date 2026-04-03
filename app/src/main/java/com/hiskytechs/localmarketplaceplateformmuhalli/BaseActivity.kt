package com.hiskytechs.localmarketplaceplateformmuhalli.core.base

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.google.android.material.appbar.MaterialToolbar

abstract class BaseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
    }

    protected fun applySystemInsets(
        root: View,
        applyTop: Boolean = true,
        applyBottom: Boolean = true,
    ) {
        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.updatePadding(
                top = if (applyTop) systemBars.top else view.paddingTop,
                bottom = if (applyBottom) systemBars.bottom else view.paddingBottom,
            )
            insets
        }
    }

    protected fun setupToolbar(toolbar: MaterialToolbar, title: CharSequence? = null) {
        if (title != null) toolbar.title = title
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    protected fun launch(destination: Class<*>, finishCurrent: Boolean = false) {
        startActivity(Intent(this, destination))
        if (finishCurrent) finish()
    }
}

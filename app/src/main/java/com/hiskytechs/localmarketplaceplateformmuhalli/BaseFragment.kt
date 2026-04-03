package com.hiskytechs.localmarketplaceplateformmuhalli.core.base

import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment

abstract class BaseFragment : Fragment() {

    protected fun applyBottomInsets(view: View) {
        ViewCompat.setOnApplyWindowInsetsListener(view) { target, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            target.updatePadding(bottom = bars.bottom)
            insets
        }
    }
}

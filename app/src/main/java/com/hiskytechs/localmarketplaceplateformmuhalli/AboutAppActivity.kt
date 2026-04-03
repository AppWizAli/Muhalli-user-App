package com.hiskytechs.localmarketplaceplateformmuhalli.ui.profile

import android.os.Bundle
import com.hiskytechs.localmarketplaceplateformmuhalli.R
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityAboutAppBinding

class AboutAppActivity : BaseActivity() {

    private lateinit var binding: ActivityAboutAppBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAboutAppBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootAboutApp)
        setupToolbar(binding.toolbar)

        binding.aboutInfoText.text = "${getString(R.string.about_company_name)}: Wholesale Market LLC\n${getString(R.string.about_location)}: Dubai, United Arab Emirates\n${getString(R.string.about_website)}: www.wholesalemarket.com\n${getString(R.string.about_licenses)}: Open source licenses available in app settings."
    }
}

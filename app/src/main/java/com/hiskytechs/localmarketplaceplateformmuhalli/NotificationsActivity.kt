package com.hiskytechs.localmarketplaceplateformmuhalli.ui.notifications

import android.os.Bundle
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.viewModels
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import com.google.android.material.card.MaterialCardView
import com.hiskytechs.localmarketplaceplateformmuhalli.R
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.data.repository.MockMarketplaceRepository
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivityNotificationsBinding

class NotificationsActivity : BaseActivity() {

    private lateinit var binding: ActivityNotificationsBinding
    private val viewModel: NotificationsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNotificationsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootNotifications)
        setupToolbar(binding.toolbar)

        binding.unreadCountText.text = getString(R.string.notifications_unread_count, viewModel.unreadCount)
        binding.markAllReadText.setOnClickListener {
            binding.unreadCountText.text = getString(R.string.notifications_unread_count, 0)
        }

        viewModel.items.forEach { notification ->
            val card = MaterialCardView(this).apply {
                setCardBackgroundColor(ContextCompat.getColor(context, R.color.surface))
                radius = resources.getDimension(R.dimen.radius_medium)
                strokeWidth = 1
                strokeColor = ContextCompat.getColor(context, if (notification.unread) R.color.primary else R.color.stroke)
                layoutParams = ViewGroup.MarginLayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                    bottomMargin = resources.getDimensionPixelSize(R.dimen.space_12)
                }
            }
            val container = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(32, 28, 32, 28)
            }
            container.addView(TextView(this).apply {
                text = notification.title
                textSize = 18f
                setTypeface(typeface, android.graphics.Typeface.BOLD)
                setTextColor(ContextCompat.getColor(context, R.color.text_primary))
            })
            container.addView(TextView(this).apply {
                text = notification.message
                setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
            })
            container.addView(TextView(this).apply {
                text = notification.relativeTime
                setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
            })
            card.addView(container)
            binding.notificationContainer.addView(card)
        }
    }
}

class NotificationsViewModel : ViewModel() {
    val items = MockMarketplaceRepository.notifications()
    val unreadCount = items.count { it.unread }
}

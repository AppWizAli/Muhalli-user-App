package com.hiskytechs.localmarketplaceplateformmuhalli.ui.chat

import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.viewModels
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import com.hiskytechs.localmarketplaceplateformmuhalli.R
import com.hiskytechs.localmarketplaceplateformmuhalli.core.base.BaseActivity
import com.hiskytechs.localmarketplaceplateformmuhalli.data.model.MessageSide
import com.hiskytechs.localmarketplaceplateformmuhalli.data.repository.MockMarketplaceRepository
import com.hiskytechs.localmarketplaceplateformmuhalli.databinding.ActivitySupplierChatBinding

class SupplierChatActivity : BaseActivity() {

    private lateinit var binding: ActivitySupplierChatBinding
    private val viewModel: ChatViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySupplierChatBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets(binding.rootSupplierChat, applyBottom = false)

        binding.backButton.setOnClickListener { finish() }
        renderMessages()
    }

    private fun renderMessages() {
        viewModel.messages.forEach { message ->
            val bubble = TextView(this).apply {
                text = "${message.message}\n${message.time}"
                textSize = 16f
                setPadding(24, 20, 24, 20)
                setTextColor(
                    ContextCompat.getColor(
                        context,
                        if (message.side == MessageSide.Outgoing) R.color.white else R.color.text_primary,
                    ),
                )
                background = ContextCompat.getDrawable(
                    context,
                    if (message.side == MessageSide.Outgoing) R.drawable.bg_chip_selected else R.drawable.bg_card_surface,
                )
            }
            val wrapper = LinearLayout(this).apply {
                layoutParams = ViewGroup.MarginLayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                    bottomMargin = resources.getDimensionPixelSize(R.dimen.space_12)
                }
                gravity = if (message.side == MessageSide.Outgoing) Gravity.END else Gravity.START
            }
            if (message.side == MessageSide.Outgoing) {
                bubble.backgroundTintList = ContextCompat.getColorStateList(this, R.color.primary)
            }
            wrapper.addView(bubble)
            binding.messagesContainer.addView(wrapper)
        }
    }
}

class ChatViewModel : ViewModel() {
    val messages = MockMarketplaceRepository.chatMessages()
}

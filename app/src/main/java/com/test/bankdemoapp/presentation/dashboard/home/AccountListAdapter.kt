package com.test.bankdemoapp.presentation.dashboard.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.test.bankdemoapp.data.remote.dashboard.BankAccount
import com.test.bankdemoapp.databinding.ItemAccountCardBinding

class AccountListAdapter(
    private val onAccountClick: (BankAccount) -> Unit = {}
) : ListAdapter<BankAccount, AccountListAdapter.AccountViewHolder>(DiffCallback) {

    inner class AccountViewHolder(private val binding: ItemAccountCardBinding)
        : RecyclerView.ViewHolder(binding.root) {

        fun bind(account: BankAccount) {
            binding.apply {
                tvAccountTitle.text = account.accountType

                // Mask account number to show only last 4 digits (e.g., "•••• 1234")
                val maskedNumber = if (account.accountNumber.length >= 4) {
                    "•••• ${account.accountNumber.takeLast(4)}"
                } else {
                    account.accountNumber
                }
                tvAccountNumber.text = maskedNumber

                // Combine currency and balance (e.g., "£5,250.00")
                tvAccountBalance.text = "${account.currency}${account.balance}"

                root.setOnClickListener {
                    onAccountClick(account)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AccountViewHolder {
        val binding = ItemAccountCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AccountViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AccountViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object DiffCallback : DiffUtil.ItemCallback<BankAccount>() {
        // Since there is no 'id' field, accountNumber uniquely identifies each account
        override fun areItemsTheSame(oldItem: BankAccount, newItem: BankAccount): Boolean {
            return oldItem.accountNumber == newItem.accountNumber
        }

        override fun areContentsTheSame(oldItem: BankAccount, newItem: BankAccount): Boolean {
            return oldItem == newItem
        }
    }
}

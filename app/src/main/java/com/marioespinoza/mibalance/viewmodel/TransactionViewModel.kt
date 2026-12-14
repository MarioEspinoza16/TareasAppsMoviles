package com.marioespinoza.mibalance.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.marioespinoza.mibalance.MiBalanceApp
import com.marioespinoza.mibalance.domain.model.Transaction
import com.marioespinoza.mibalance.domain.model.TransactionFilter

class TransactionViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = (application as MiBalanceApp).transactionRepository

    suspend fun getTransactions(filter: TransactionFilter): List<Transaction> = repository.find(filter)

    suspend fun getTransaction(id: String): Transaction? = repository.findById(id)

    suspend fun getAllTransactions(): List<Transaction> = repository.getAll()

    suspend fun saveTransaction(transaction: Transaction): Transaction = repository.save(transaction)

    suspend fun removeTransaction(id: String) {
        repository.delete(id)
    }
}

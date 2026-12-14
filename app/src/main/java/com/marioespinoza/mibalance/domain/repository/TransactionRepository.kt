package com.marioespinoza.mibalance.domain.repository

import com.marioespinoza.mibalance.domain.model.Transaction
import com.marioespinoza.mibalance.domain.model.TransactionFilter

interface TransactionRepository {
    suspend fun getAll(): List<Transaction>
    suspend fun findById(id: String): Transaction?
    suspend fun save(transaction: Transaction): Transaction
    suspend fun delete(id: String)
    suspend fun find(filter: TransactionFilter): List<Transaction> = getAll().filter(filter::matches)
}

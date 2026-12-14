package com.marioespinoza.mibalance.data.local

import com.marioespinoza.mibalance.domain.model.Transaction
import com.marioespinoza.mibalance.domain.repository.TransactionRepository

class TransactionRoomRepository(private val dao: TransactionDao) : TransactionRepository {
    override suspend fun getAll(): List<Transaction> {
        return dao.getAll().map { it.toDomain() }
    }

    override suspend fun findById(id: String): Transaction? {
        val number = id.toLongOrNull() ?: return null
        return dao.findById(number)?.toDomain()
    }

    override suspend fun save(transaction: Transaction): Transaction {
        if (transaction.id.isBlank()) {
            val id = dao.insert(transaction.toEntity())
            return transaction.copy(id = id.toString())
        }
        require(dao.update(transaction.toEntity()) == 1) { "Transaction not found" }
        return transaction
    }

    override suspend fun delete(id: String) {
        val number = id.toLongOrNull() ?: return
        dao.delete(number)
    }
}

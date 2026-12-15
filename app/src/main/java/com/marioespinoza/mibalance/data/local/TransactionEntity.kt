package com.marioespinoza.mibalance.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.marioespinoza.mibalance.domain.model.Category
import com.marioespinoza.mibalance.domain.model.Transaction
import com.marioespinoza.mibalance.domain.model.TransactionType
import java.time.LocalDate

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val type: TransactionType,
    val amountMinor: Long,
    val date: LocalDate,
    val category: Category,
    val description: String,
    val odometerKm: Long?,
    val fuelLiters: String?
)

fun TransactionEntity.toDomain(): Transaction {
    return Transaction(id.toString(), type, amountMinor, date, category,
        description, odometerKm, fuelLiters)
}

fun Transaction.toEntity(): TransactionEntity {
    return TransactionEntity(if (id.isBlank()) 0L else id.toLong(), type,
        amountMinor, date, category, description, odometerKm, fuelLiters)
}

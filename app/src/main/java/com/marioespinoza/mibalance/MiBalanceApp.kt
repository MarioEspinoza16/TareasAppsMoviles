package com.marioespinoza.mibalance

import android.app.Application
import com.marioespinoza.mibalance.data.local.AppDatabase
import com.marioespinoza.mibalance.data.local.TransactionRoomRepository
import com.marioespinoza.mibalance.domain.repository.TransactionRepository

class MiBalanceApp : Application() {
    val database: AppDatabase by lazy {
        AppDatabase.getDatabase(this)
    }

    val transactionRepository: TransactionRepository by lazy {
        TransactionRoomRepository(database.transactionDao())
    }
}

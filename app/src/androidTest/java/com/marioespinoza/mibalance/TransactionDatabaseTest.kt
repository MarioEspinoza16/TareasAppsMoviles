package com.marioespinoza.mibalance

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.marioespinoza.mibalance.data.local.AppDatabase
import com.marioespinoza.mibalance.data.local.TransactionRoomRepository
import com.marioespinoza.mibalance.domain.model.Category
import com.marioespinoza.mibalance.domain.model.MonthlySummary
import com.marioespinoza.mibalance.domain.model.Transaction
import com.marioespinoza.mibalance.domain.model.TransactionFilter
import com.marioespinoza.mibalance.domain.model.TransactionType
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import java.time.LocalDate
import java.time.YearMonth

@RunWith(AndroidJUnit4::class)
class TransactionDatabaseTest {
    @Test
    fun crudAndPersistence() = runBlocking {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val name = "mibalance_test_database"
        context.deleteDatabase(name)
        var database = Room.databaseBuilder(context, AppDatabase::class.java, name).build()

        try {
            var repository = TransactionRoomRepository(database.transactionDao())
            val date = LocalDate.of(2026, 12, 1)
            val income = repository.save(Transaction(type = TransactionType.INCOME,
                amountMinor = 2500000L, date = date, category = Category.DRIVING,
                description = "Driving"))
            val expense = repository.save(Transaction(type = TransactionType.EXPENSE,
                amountMinor = 1250050L, date = date, category = Category.FUEL,
                description = "Fuel", odometerKm = 82000L, fuelLiters = "20.5"))
            assertEquals("1", income.id)
            assertEquals("2", expense.id)
            assertEquals(expense, repository.findById("2"))
            assertNull(repository.findById("20"))
            assertEquals(2, repository.getAll().size)
            assertEquals(1249950L, MonthlySummary.from(
                repository.find(TransactionFilter(YearMonth.from(date)))).balanceMinor)

            // Close and reopen the database using the same file.
            database.close()
            database = Room.databaseBuilder(context, AppDatabase::class.java, name).build()
            repository = TransactionRoomRepository(database.transactionDao())
            assertEquals(expense, repository.findById("2"))
            assertEquals(income, repository.findById("1"))

            val updated = repository.save(expense.copy(amountMinor = 1000000L))
            assertEquals("2", updated.id)
            assertEquals(updated, repository.findById("2"))
            assertEquals(2, repository.getAll().size)
            repository.delete("2")
            assertNull(repository.findById("2"))

            // Reopening also preserves the sequence and the deletion.
            database.close()
            database = Room.databaseBuilder(context, AppDatabase::class.java, name).build()
            repository = TransactionRoomRepository(database.transactionDao())
            assertNull(repository.findById("2"))
            assertEquals(1, repository.getAll().size)
            val next = repository.save(expense.copy(id = ""))
            assertEquals("3", next.id)
            assertEquals(income, repository.findById("1"))
        } finally {
            database.close()
            context.deleteDatabase(name)
        }
    }
}

package com.marioespinoza.mibalance.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import android.database.sqlite.SQLiteException
import com.marioespinoza.mibalance.R
import com.marioespinoza.mibalance.domain.model.TransactionType
import com.marioespinoza.mibalance.util.dateText
import com.marioespinoza.mibalance.util.confirmAction
import com.marioespinoza.mibalance.util.labelRes
import com.marioespinoza.mibalance.util.money
import com.marioespinoza.mibalance.util.setupScreen
import com.marioespinoza.mibalance.util.toast
import com.marioespinoza.mibalance.viewmodel.TransactionViewModel

class DetailActivity : AppCompatActivity() {
    private val viewModel by lazy { ViewModelProvider(this)[TransactionViewModel::class.java] }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)
        setupScreen()
    }

    override fun onResume() {
        super.onResume()
        lifecycleScope.launch {
            try {
                val id = intent.getStringExtra("transaction_id")
                val transaction = if (id == null) null else viewModel.getTransaction(id)
                if (transaction == null) {
                    toast(R.string.error_not_found)
                    finish()
                    return@launch
                }

                findViewById<TextView>(R.id.transactionId).text = getString(R.string.transaction_id_value, transaction.id)
                val income = transaction.type == TransactionType.INCOME
                findViewById<TextView>(R.id.category).setText(transaction.category.labelRes)
                findViewById<TextView>(R.id.amount).text = money(transaction.amountMinor)
                findViewById<TextView>(R.id.amount).setTextColor(getColor(if (income) R.color.income else R.color.expense))
                findViewById<TextView>(R.id.type).setText(if (income) R.string.income else R.string.expense)
                findViewById<TextView>(R.id.date).text = dateText(transaction.date)
                findViewById<TextView>(R.id.description).text = transaction.description.ifBlank { getString(R.string.no_description) }

                val odometer = findViewById<TextView>(R.id.odometer)
                odometer.visibility = if (transaction.odometerKm == null) View.GONE else View.VISIBLE
                odometer.text = getString(R.string.odometer_value, transaction.odometerKm?.toString().orEmpty())
                val liters = findViewById<TextView>(R.id.liters)
                liters.visibility = if (transaction.fuelLiters == null) View.GONE else View.VISIBLE
                liters.text = getString(R.string.liters_value, transaction.fuelLiters.orEmpty())

                findViewById<Button>(R.id.edit).setOnClickListener {
                    startActivity(Intent(this@DetailActivity, TransactionEditActivity::class.java).putExtra("transaction_id", transaction.id))
                }
                findViewById<Button>(R.id.delete).setOnClickListener {
                    confirmAction(R.string.confirm_delete, R.string.delete_question, R.string.delete) {
                        val deleteButton = findViewById<Button>(R.id.delete)
                        deleteButton.isEnabled = false
                        lifecycleScope.launch {
                            try {
                                viewModel.removeTransaction(transaction.id)
                                toast(R.string.deleted)
                                finish()
                            } catch (error: SQLiteException) {
                                toast(R.string.database_error)
                                deleteButton.isEnabled = true
                            }
                        }
                    }
                }
            } catch (error: SQLiteException) {
                toast(R.string.database_error)
                finish()
            }
        }
    }
}

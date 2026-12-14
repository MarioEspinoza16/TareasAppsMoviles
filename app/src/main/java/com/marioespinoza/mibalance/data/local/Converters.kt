package com.marioespinoza.mibalance.data.local

import androidx.room.TypeConverter
import com.marioespinoza.mibalance.domain.model.Category
import com.marioespinoza.mibalance.domain.model.TransactionType
import java.time.LocalDate

class Converters {
    @TypeConverter
    fun fromDate(value: LocalDate): String = value.toString()

    @TypeConverter
    fun toDate(value: String): LocalDate = LocalDate.parse(value)

    @TypeConverter
    fun fromType(value: TransactionType): String = value.name

    @TypeConverter
    fun toType(value: String): TransactionType = TransactionType.valueOf(value)

    @TypeConverter
    fun fromCategory(value: Category): String = value.name

    @TypeConverter
    fun toCategory(value: String): Category = Category.valueOf(value)
}

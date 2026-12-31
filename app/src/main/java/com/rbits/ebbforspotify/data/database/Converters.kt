package com.rbits.ebbforspotify.data.database

import androidx.room3.ColumnTypeConverter
import java.time.LocalDate

object Converters {
    @ColumnTypeConverter
    fun localDateToString(value: LocalDate): String = value.toString()

    @ColumnTypeConverter
    fun localDateFromString(value: String): LocalDate = LocalDate.parse(value)
}
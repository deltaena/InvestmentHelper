package com.investmentHelper.statements

import com.investmentHelper.columns.Currency

class CurrencyConversion(override val map: LinkedHashMap<String, String>) : Statement {

    val notes: String = extractNotes()
    val id: String = extractId()

    val conversionFrom: Double = extractConversionFrom()
    val conversionFromCurrency: Currency = extractConversionFromCurrency()

    val conversionTo: Double = extractConversionTo()
    val conversionToCurrency: Currency = extractConversionToCurrency()

    val conversionFee: Double = extractConversionFee()
    val conversionFeeCurrency: Currency = extractConversionFeeCurrency()
}
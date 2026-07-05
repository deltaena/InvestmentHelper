package com.investmentHelper.statements

import com.investmentHelper.columns.Currency
import com.investmentHelper.columns.Header

class Operation(override val map: LinkedHashMap<String, String>) : Statement {

    val isBuy: Boolean = action.name.lowercase().contains("buy")

    val id: String = extractId()

    val isin: String = extractIsin()
    val ticker: String = extractTicker()
    val name: String = extractName()

    val shares: Double = extractShares()
    val sharePrice: Double = extractSharePrice()
    val shareCurrency: Currency = extractShareCurrency()

    val exchangeRate: Double = extractExchangeRate()

    val result: Double = extractResult(isBuy)
    val resultCurrency: Currency = extractResultCurrency()

    val withholdingTax: Double = extractWithholdingTax()
    val withholdingTaxCurrency: Currency = extractWithholdingTaxCurrency()

    val finraFee: Double = extractFinraFee()
    val finraFeeCurrency: Currency = extractFinraFeeCurrency()

    fun checkShares() {
        val sharesStr = getColumnValue(Header.NoOfShares)

        println("$name sharesStr = $sharesStr vs $shares")
    }
}
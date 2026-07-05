package com.investmentHelper.statements

import com.investmentHelper.columns.Currency

class Dividend(override val map: LinkedHashMap<String, String>) : Statement {

    val isin: String = extractIsin()
    val ticker: String = extractTicker()
    val name: String = extractName()

    val shares: Double = extractShares()
    val sharePrice: Double = extractSharePrice()
    val shareCurrency: Currency = extractShareCurrency()

    val exchangeRate: Double = extractExchangeRate()

    val withholdingTax: Double = extractWithholdingTax()
    val withholdingTaxCurrency: Currency = extractWithholdingTaxCurrency()
}
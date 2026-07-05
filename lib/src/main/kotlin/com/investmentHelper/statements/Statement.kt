package com.investmentHelper.statements

import com.investmentHelper.columns.Action
import com.investmentHelper.columns.Currency
import com.investmentHelper.columns.Header
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

//transaction header ->
//Action,Time,ISIN,Ticker,Name,Notes,ID,No. of shares,Price / share,Currency (Price / share),Exchange rate,Result,Currency (Result),Total,Currency (Total),Withholding tax,Currency (Withholding tax),Finra fee,Currency conversion from amount,Currency (Currency conversion from amount),Currency conversion to amount,Currency (Currency conversion to amount),Currency conversion fee,Currency (Currency conversion fee),Currency (Finra fee)

interface Statement {

    val map: LinkedHashMap<String, String>

    val action: Action
        get() = extractAction()

    val dateTime: LocalDateTime
        get() = extractDateTime()

    val total: Double
        get() = extractTotal()
    val totalCurrency: Currency
        get() = extractTotalCurrency()


    fun getColumnValue(columnName: Header, cleanup: Boolean = false): String {
        val res = map[columnName.value].orEmpty()

        val specialChars = Regex("""[^0-9a-zA-Z]+""")
        return if(cleanup) res.replace(specialChars, "") else res
    }

    private fun extractAction(): Action {
        val columnValue = getColumnValue(Header.Action, cleanup = true).lowercase()
        val actionValue: Action? = Action.entries.firstOrNull { it.name.lowercase() == columnValue }

        if(actionValue == null){
            println("No action found for $columnValue")
            return Action.Default
        }

        return actionValue
    }

    private fun extractDateTime(): LocalDateTime {
        val dateStr = getColumnValue(Header.Time)

        val pattern = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")

        return LocalDateTime.parse(dateStr, pattern)
    }

    fun extractIsin(): String {
        val isin: String = getColumnValue(Header.Isin)

        if(isin.length != 12){
            throw Exception("DELTAERROR Invalid ISIN length")
        }

        return isin
    }

    fun extractTicker(): String {
        val ticker: String = getColumnValue(Header.Ticker)

        if(ticker.length > 5){
            throw Exception("DELTAERROR Invalid Ticker length")
        }

        return ticker
    }

    fun extractName(): String {
        return getColumnValue(Header.Name)
    }

    fun extractNotes(): String {
        return getColumnValue(Header.Notes)
    }

    fun extractId(): String {
        return getColumnValue(Header.Id)
   }

    fun extractShares(): Double {
        return getColumnValue(Header.NoOfShares).toDouble()
    }
    fun extractSharePrice(): Double {
        return getColumnValue(Header.PriceShare).toDouble()
    }
    fun extractShareCurrency(): Currency {
        return extractCurrency(Header.CurrencyPriceShare)
    }

    fun extractExchangeRate(): Double {
        return getColumnValue(Header.ExchangeRate).toDouble()
    }

    fun extractResult(isBuy: Boolean): Double {
        if(isBuy) return 0.00

        return getColumnValue(Header.Result).toDouble()
    }
    fun extractResultCurrency(): Currency {
        return extractCurrency(Header.CurrencyResult, canBeEmpty = true)
    }

    fun extractTotal(): Double {
        return getColumnValue(Header.Total).toDouble()
    }
    fun extractTotalCurrency(): Currency {
        return extractCurrency(Header.CurrencyTotal)
    }

    fun extractWithholdingTax(): Double {
        val tax = getColumnValue(Header.WithholdingTax)

        if(tax.isEmpty()) return 0.00

        return tax.toDouble()
    }
    fun extractWithholdingTaxCurrency(): Currency {
        return extractCurrency(Header.CurrencyWithholdingTax, canBeEmpty = true)
    }

    fun extractFinraFee(): Double {
        val fee = getColumnValue(Header.FinraFee)

        return if(fee.isEmpty()) 0.00 else fee.toDouble()
    }
    fun extractFinraFeeCurrency(): Currency {
        return extractCurrency(Header.CurrencyFinraFee, canBeEmpty = true)
    }

    fun extractConversionFrom(): Double {
        return getColumnValue(Header.CurrencyConversionFromAmount).toDouble()
    }
    fun extractConversionFromCurrency(): Currency {
        return extractCurrency(Header.CurrencyCurrencyConversionFromAmount)
    }

    fun extractConversionTo(): Double {
        return getColumnValue(Header.CurrencyConversionToAmount).toDouble()
    }
    fun extractConversionToCurrency(): Currency {
        return extractCurrency(Header.CurrencyCurrencyConversionToAmount)
    }

    fun extractConversionFee(): Double {
        return getColumnValue(Header.CurrencyConversionFee).toDouble()
    }
    fun extractConversionFeeCurrency(): Currency {
        return extractCurrency(Header.CurrencyCurrencyConversionFee)
    }

    private fun extractCurrency(header: Header, canBeEmpty: Boolean = false): Currency {
        val currencyStr = getColumnValue(header)

        if(!canBeEmpty && currencyStr.isEmpty()){
            throw Exception("DELTAERROR currency at $header can't be empty")
        }

        return if(currencyStr.isEmpty()) Currency.X else Currency.valueOf(getColumnValue(header))
    }


    //Currency conversion from amount=, Currency (Currency conversion from amount)=, Currency conversion to amount=, Currency (Currency conversion to amount)=, Currency conversion fee=, Currency (Currency conversion fee)=,

}
















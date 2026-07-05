package com.investmentHelper.columns

/*
Action,Time,ISIN,Ticker,Name,Notes,ID,No. of shares,Price / share,Currency (Price / share),
Exchange rate,Result,Currency (Result),Total,Currency (Total),Withholding tax,Currency (Withholding tax),
Finra fee,Currency conversion from amount,Currency (Currency conversion from amount),Currency conversion to amount,
Currency (Currency conversion to amount),Currency conversion fee,Currency (Currency conversion fee),
Currency (Finra fee)
 */

enum class Header(val value: String) {
    Action("Action"),
    Time("Time"),
    Isin("ISIN"),
    Ticker("Ticker"),
    Name("Name"),
    Notes("Notes"),
    Id("ID"),
    NoOfShares("No. of shares"),
    PriceShare("Price / share"),
    CurrencyPriceShare("Currency (Price / share)"),
    ExchangeRate("Exchange rate"),
    Result("Result"),
    CurrencyResult("Currency (Result)"),
    Total("Total"),
    CurrencyTotal("Currency (Total)"),
    WithholdingTax("Withholding tax"),
    CurrencyWithholdingTax("Currency (Withholding tax)"),
    FinraFee("Finra fee"),
    CurrencyFinraFee("Currency (Finra fee)"),
    CurrencyConversionFromAmount("Currency conversion from amount"),
    CurrencyCurrencyConversionFromAmount("Currency (Currency conversion from amount)"),
    CurrencyConversionToAmount("Currency conversion to amount"),
    CurrencyCurrencyConversionToAmount("Currency (Currency conversion to amount)"),
    CurrencyConversionFee("Currency conversion fee"),
    CurrencyCurrencyConversionFee("Currency (Currency conversion fee)"),
}
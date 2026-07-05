package com.investmentHelper.columns

enum class Action {
    //Operation
    MarketSell,
    MarketBuy,
    LimitSell,
    LimitBuy,
    StopLimitSell,

    //Dividend
    DividendDividend,

    //CurrencyConversion
    CurrencyConversion,

    //Movement
    Deposit,
    Withdrawal,

    Default
}
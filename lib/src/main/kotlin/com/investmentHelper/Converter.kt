package com.investmentHelper

import com.jsoizo.kotlincsv.csvReader
import com.jsoizo.kotlincsv.reader.readFromFile
import com.jsoizo.kotlincsv.reader.withHeader


import com.investmentHelper.columns.Action
import com.investmentHelper.columns.Header
import com.investmentHelper.statements.CurrencyConversion
import com.investmentHelper.statements.Dividend

import com.investmentHelper.statements.Movement
import com.investmentHelper.statements.Operation
import com.investmentHelper.statements.Statement


class Converter(val statementPath: String) {

    fun getCompanies(): List<Company> {
        return getStatements()
            .filterIsInstance<Operation>()
            .groupBy { statement -> statement.name }
            .map { Company(it.key, it.value) }
    }

    fun getStatements(): List<Statement> {
        val rows: List<LinkedHashMap<String, String>> = csvReader().readFromFile(statementPath) { csv ->
            csv.withHeader().toList()
        }

        return rows.map { row ->
            when(extractAction(row)) {
                Action.MarketBuy, Action.MarketSell, Action.LimitSell,
                    Action.LimitBuy, Action.StopLimitSell -> Operation(row)

                Action.Deposit, Action.Withdrawal -> Movement(row)

                Action.DividendDividend -> Dividend(row)

                Action.CurrencyConversion -> CurrencyConversion(row)

                else -> throw Exception("DELTAERROR: No action found for ${row[Header.Action.value]}")
            }
        }
    }

    fun extractAction(row: LinkedHashMap<String, String>): Action? {

        val columnValue = Utils().getColumnValue(row, Header.Action).lowercase()
        val actionValue: Action? = Action.entries.firstOrNull { it.name.lowercase() == columnValue }

        return actionValue
    }
}
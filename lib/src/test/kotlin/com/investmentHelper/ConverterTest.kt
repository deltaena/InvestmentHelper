package com.investmentHelper

import com.investmentHelper.statements.CurrencyConversion
import com.investmentHelper.statements.Dividend
import com.investmentHelper.statements.Movement
import com.investmentHelper.statements.Operation
import org.junit.jupiter.api.assertThrows
import kotlin.test.Test
import kotlin.test.assertEquals

class ConverterTest {
    private val t212StatementPath = "/home/deltaena/Documents/FinanceFiles/test/trading212.csv"
    val converter = Converter(t212StatementPath)

    private val badT212StatementPath = "/home/deltaena/Documents/FinanceFiles/test/trading212Bad.csv"
    val badConverter = Converter(badT212StatementPath)

    @Test fun getStatementsTest() {
        println("testing statements size...")
        assertEquals(converter.getStatements().size, 322)
        println("check")

        println()
        println("----------------------------------------------------------------")

        println("testing actions mapping...")
        println()
        println("operations size")

        assertEquals(converter.getStatements().filterIsInstance<Operation>().size, 300)

        println("movements size")
        assertEquals(converter.getStatements().filterIsInstance<Movement>().size, 12)

        println("dividend size")
        assertEquals(converter.getStatements().filterIsInstance<Dividend>().size, 1)

        println("currency conversion size")
        assertEquals(converter.getStatements().filterIsInstance<CurrencyConversion>().size, 9)

        println()
        println("----------------------------------------------------------------")

        println("testing bad action")
        val exception = assertThrows<Exception>{
            badConverter.getStatements()
        }

        println(exception.message)
        assert(exception.message == "DELTAERROR: No action found for Market sel")
    }
}
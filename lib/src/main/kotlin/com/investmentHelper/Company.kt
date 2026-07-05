package com.investmentHelper

import com.investmentHelper.statements.Operation
import java.math.BigDecimal
import java.time.LocalDateTime

class Company (val name: String, val operations: List<Operation>) {

    val balance: Double = operations.sumOf { it.result + it.finraFee }

    val loses: Double = operations.map{ it.result }.filter { it < 0 }.sum()

    fun canCoverLoses(): Map<String, Double> {
        var coveredLoses = 0.0
        var stagedLoses = 0.0
        var sharesBalance = BigDecimal(0)

        for (i in operations.indices){

            val accOperation = operations[i]
            val isLoss = accOperation.result < 0

            if(accOperation.isBuy) sharesBalance += accOperation.shares.toBigDecimal()
            else sharesBalance -= accOperation.shares.toBigDecimal()

            if(isLoss && accOperation.dateTime.year == 2026) {
                stagedLoses += accOperation.result

                val lossDate = accOperation.dateTime
                val coverLossDate = lossDate.plusDays(62)

                val isLastOperation = i == operations.size - 1

                val nextDate = if(isLastOperation) LocalDateTime.now()
                else operations[i + 1].dateTime

                val canCover = coverLossDate <= nextDate

                if(canCover && sharesBalance.compareTo(BigDecimal.ZERO) == 0){
                    coveredLoses = stagedLoses
                    stagedLoses = 0.0
                }
            }
        }

        return mapOf("covered" to coveredLoses, "uncovered" to stagedLoses)
    }
}
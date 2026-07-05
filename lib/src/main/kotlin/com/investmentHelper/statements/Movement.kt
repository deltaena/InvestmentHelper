package com.investmentHelper.statements

class Movement(override val map: LinkedHashMap<String, String>) : Statement {

    val id: String = extractId()

    val notes: String = extractNotes()
}
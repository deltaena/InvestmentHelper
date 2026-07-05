package com.investmentHelper

import com.investmentHelper.columns.Header

class Utils {

    fun getColumnValue(row: LinkedHashMap<String, String>, columnName: Header): String {
        val specialChars = Regex("""[^0-9a-zA-Z]+""")

        val res = row[columnName.value].orEmpty().replace(specialChars, "")

        return res
    }
}
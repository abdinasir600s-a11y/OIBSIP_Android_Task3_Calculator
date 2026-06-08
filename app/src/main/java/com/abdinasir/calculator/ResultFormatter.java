package com.abdinasir.calculator;

import java.text.DecimalFormat;

public class ResultFormatter {
    public static String format(double value) {
        DecimalFormat df = new DecimalFormat("0.########"); // up to 8 decimal places
        String result = df.format(value);
        // Sometimes DecimalFormat might output -0, prevent that
        if (result.equals("-0")) {
            return "0";
        }
        return result;
    }
}

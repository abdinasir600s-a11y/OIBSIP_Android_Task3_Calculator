package com.abdinasir.calculator;

public class CalculatorEngine {
    public String calculate(double num1, double num2, String operator) {
        double result = 0;
        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "×":
                result = num1 * num2;
                break;
            case "÷":
                if (num2 == 0) {
                    return "Cannot divide by zero";
                }
                result = num1 / num2;
                break;
            default:
                return "Invalid Input";
        }
        return ResultFormatter.format(result);
    }
}

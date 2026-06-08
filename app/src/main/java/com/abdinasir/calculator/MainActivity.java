package com.abdinasir.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TextView tvExpression;
    private TextView tvResult;
    private CalculatorEngine engine;

    private String currentInput = "";
    private String firstOperand = "";
    private String operator = "";
    private boolean isError = false;
    private boolean isResultDisplayed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvExpression = findViewById(R.id.tvExpression);
        tvResult = findViewById(R.id.tvResult);
        engine = new CalculatorEngine();

        setupButtons();
    }

    private void setupButtons() {
        int[] numIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4, 
                        R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};
        
        View.OnClickListener numListener = v -> {
            if (isError) {
                clearAll();
            }
            if (isResultDisplayed) {
                currentInput = "";
                isResultDisplayed = false;
            }
            Button b = (Button) v;
            currentInput += b.getText().toString();
            updateDisplay();
        };

        for (int id : numIds) {
            findViewById(id).setOnClickListener(numListener);
        }

        findViewById(R.id.btnDecimal).setOnClickListener(v -> {
            if (isError) {
                clearAll();
            }
            if (isResultDisplayed) {
                currentInput = "0";
                isResultDisplayed = false;
            }
            if (!currentInput.contains(".")) {
                if (currentInput.isEmpty()) {
                    currentInput = "0.";
                } else {
                    currentInput += ".";
                }
                updateDisplay();
            }
        });

        int[] opIds = {R.id.btnAdd, R.id.btnSubtract, R.id.btnMultiply, R.id.btnDivide};
        View.OnClickListener opListener = v -> {
            if (isError) return;
            Button b = (Button) v;
            String op = b.getText().toString();
            
            if (!currentInput.isEmpty()) {
                if (!firstOperand.isEmpty() && !operator.isEmpty()) {
                    calculate(false);
                } else {
                    firstOperand = currentInput;
                }
                operator = op;
                currentInput = "";
                tvExpression.setText(firstOperand + " " + operator);
            } else if (!firstOperand.isEmpty()) {
                operator = op;
                tvExpression.setText(firstOperand + " " + operator);
            }
        };

        for (int id : opIds) {
            findViewById(id).setOnClickListener(opListener);
        }

        findViewById(R.id.btnEquals).setOnClickListener(v -> {
            if (isError || currentInput.isEmpty() || firstOperand.isEmpty() || operator.isEmpty()) return;
            tvExpression.setText(firstOperand + " " + operator + " " + currentInput + " =");
            calculate(true);
        });

        findViewById(R.id.btnClear).setOnClickListener(v -> clearAll());

        findViewById(R.id.btnBackspace).setOnClickListener(v -> {
            if (isError) {
                clearAll();
                return;
            }
            if (isResultDisplayed) {
                tvExpression.setText("");
                isResultDisplayed = false;
                return;
            }
            if (!currentInput.isEmpty()) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
                if (currentInput.isEmpty()) {
                    tvResult.setText("0");
                } else {
                    updateDisplay();
                }
            }
        });
    }

    private void calculate(boolean fromEquals) {
        try {
            double num1 = Double.parseDouble(firstOperand);
            double num2 = Double.parseDouble(currentInput);
            String result = engine.calculate(num1, num2, operator);
            
            if (result.equals("Cannot divide by zero") || result.equals("Invalid Input")) {
                tvResult.setText(result);
                isError = true;
                currentInput = "";
                firstOperand = "";
                operator = "";
            } else {
                tvResult.setText(result);
                if (fromEquals) {
                    currentInput = result; 
                    firstOperand = "";
                    operator = "";
                    isResultDisplayed = true;
                } else {
                    firstOperand = result;
                    currentInput = "";
                }
            }
        } catch (NumberFormatException e) {
            tvResult.setText("Error");
            isError = true;
        }
    }

    private void updateDisplay() {
        if (currentInput.isEmpty()) {
            tvResult.setText("0");
        } else {
            tvResult.setText(currentInput);
        }
    }

    private void clearAll() {
        currentInput = "";
        firstOperand = "";
        operator = "";
        isError = false;
        isResultDisplayed = false;
        tvExpression.setText("");
        tvResult.setText("0");
    }
}

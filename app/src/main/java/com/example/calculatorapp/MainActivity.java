
package com.example.calculatorapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView display;
    double firstNumber = 0;
    String operator = "";
    boolean newNumber = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);

        int[] numberIds = {
                R.id.b0, R.id.b1, R.id.b2, R.id.b3,
                R.id.b4, R.id.b5, R.id.b6, R.id.b7,
                R.id.b8, R.id.b9
        };

        for (int i = 0; i < 10; i++) {
            final String number = String.valueOf(i);

            findViewById(numberIds[i]).setOnClickListener(v -> {
                if (newNumber || display.getText().toString().equals("0")) {
                    display.setText(number);
                    newNumber = false;
                } else {
                    display.append(number);
                }
            });
        }

        findViewById(R.id.dot).setOnClickListener(v -> {
            if (newNumber) {
                display.setText("0.");
                newNumber = false;
            } else if (!display.getText().toString().contains(".")) {
                display.append(".");
            }
        });

        findViewById(R.id.plus).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.minus).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.multiply).setOnClickListener(v -> setOperator("*"));
        findViewById(R.id.divide).setOnClickListener(v -> setOperator("/"));

        findViewById(R.id.equal).setOnClickListener(v -> calculate());

        findViewById(R.id.clear).setOnClickListener(v -> {
            display.setText("0");
            firstNumber = 0;
            operator = "";
            newNumber = true;
        });

        findViewById(R.id.delete).setOnClickListener(v -> {
            String value = display.getText().toString();

            if (value.length() > 1) {
                display.setText(value.substring(0, value.length() - 1));
            } else {
                display.setText("0");
                newNumber = true;
            }
        });
    }

    private void setOperator(String op) {
        firstNumber = Double.parseDouble(
                display.getText().toString());
        operator = op;
        newNumber = true;
    }

    private void calculate() {
        if (operator.isEmpty() || newNumber) return;

        double secondNumber = Double.parseDouble(
                display.getText().toString());

        double result = 0;

        switch (operator) {
            case "+":
                result = firstNumber + secondNumber;
                break;

            case "-":
                result = firstNumber - secondNumber;
                break;

            case "*":
                result = firstNumber * secondNumber;
                break;

            case "/":
                if (secondNumber == 0) {
                    display.setText(R.string.divide_error);
                    operator = "";
                    newNumber = true;
                    return;
                }
                result = firstNumber / secondNumber;
                break;
        }

        if (result == (long) result) {
            display.setText(String.valueOf((long) result));
        } else {
            display.setText(String.valueOf(result));
        }

        operator = "";
        newNumber = true;
    }
}

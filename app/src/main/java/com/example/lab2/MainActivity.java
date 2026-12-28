package com.example.lab2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText display;

    double num1, num2, result;
    char operator;

    boolean newNumber = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);

        // Number buttons
        int[] numbers = {
                R.id.b0, R.id.b1, R.id.b2, R.id.b3,
                R.id.b4, R.id.b5, R.id.b6, R.id.b7,
                R.id.b8, R.id.b9
        };

        for (int id : numbers) {

            Button btn = findViewById(id);

            btn.setOnClickListener(v -> {

                String value = btn.getText().toString();

                if (newNumber) {
                    display.setText(value);
                    newNumber = false;
                } else {
                    display.append(value);
                }
            });
        }

        // Addition
        findViewById(R.id.add).setOnClickListener(v -> setOperator('+'));

        // Subtraction
        findViewById(R.id.sub).setOnClickListener(v -> setOperator('-'));

        // Multiplication
        findViewById(R.id.mul).setOnClickListener(v -> setOperator('*'));

        // Division
        findViewById(R.id.div).setOnClickListener(v -> setOperator('/'));

        // Decimal point
        findViewById(R.id.dot).setOnClickListener(v -> {

            if (newNumber) {
                display.setText("0.");
                newNumber = false;
            }
            else if (!display.getText().toString().contains(".")) {
                display.append(".");
            }
        });

        // Equal button
        findViewById(R.id.equal).setOnClickListener(v -> calculate());

        // Clear button
        findViewById(R.id.clear).setOnClickListener(v -> {

            display.setText("");
            num1 = 0;
            num2 = 0;
            result = 0;
            operator = '\0';
            newNumber = true;
        });
    }

    // Store first number and operator
    void setOperator(char op) {

        String input = display.getText().toString();

        if (input.isEmpty() || input.equals(".")) {
            return;
        }

        num1 = Double.parseDouble(input);

        operator = op;

        newNumber = true;
    }

    // Perform calculation
    void calculate() {

        String input = display.getText().toString();

        if (operator == '\0' || input.isEmpty() || input.equals(".")) {
            return;
        }

        num2 = Double.parseDouble(input);

        switch (operator) {

            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                if (num2 == 0) {
                    Toast.makeText(this,
                            "Cannot divide by zero",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                result = num1 / num2;
                break;
        }

        display.setText(String.valueOf(result));


        operator = '\0';
        newNumber = true;
    }
}

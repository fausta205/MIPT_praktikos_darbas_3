package com.example.mipt_praktikos_darbas_3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView txtDisplay;
    private double firstValue = 0;
    private String currentOperation = "";
    private boolean shouldClearOnNextInput = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        txtDisplay = findViewById(R.id.txtDisplay);

        setNumberListeners();
        setOperationListeners();
    }
    private void setNumberListeners() {
        int[] numberButtons = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};

        View.OnClickListener listener = v -> {
            if (shouldClearOnNextInput) {
                txtDisplay.setText("");
                shouldClearOnNextInput = false;
            }
            Button b = (Button) v;
            txtDisplay.append(b.getText());
        };
        for (int id : numberButtons)
            findViewById(id).setOnClickListener(listener);
    }

    private void setOperationListeners() {
        findViewById(R.id.btnAdd).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btnSub).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.btnMul).setOnClickListener(v -> setOperator("*"));
        findViewById(R.id.btnDiv).setOnClickListener(v -> setOperator("/"));
        findViewById(R.id.btnEquals).setOnClickListener(v -> calculate());
        findViewById(R.id.btnClear).setOnClickListener(v -> txtDisplay.setText("0"));
        findViewById(R.id.btnBack).setOnClickListener(v -> {
            String t = txtDisplay.getText().toString();
            if(t.length() > 1)
                txtDisplay.setText(t.substring(0, t.length() - 1));
            else txtDisplay.setText("0");
        });
        findViewById(R.id.btnSign).setOnClickListener(v -> {
            String t = txtDisplay.getText().toString();
            if(t.startsWith("-"))
                txtDisplay.setText(t.substring(1));
            else if(!t.equals("0"))
                txtDisplay.setText("-" + t);
        });
        findViewById(R.id.btnSqrt).setOnClickListener(v -> {
            double value = Double.parseDouble(txtDisplay.getText().toString());
            txtDisplay.setText(String.valueOf(Math.sqrt(value)));
        });
    }
    private void setOperator(String op) {
        firstValue = Double.parseDouble(txtDisplay.getText().toString());
        currentOperation = op;
        shouldClearOnNextInput = true;
    }
    private void calculate() {
        double secondValue = Double.parseDouble(txtDisplay.getText().toString());
        double result = firstValue;

        switch (currentOperation) {
            case "+": result += secondValue; break;
            case "-": result -= secondValue; break;
            case "*": result *= secondValue; break;
            case "/":
                if (secondValue != 0) result /= secondValue;
                break;
        }
        txtDisplay.setText(String.valueOf(result));
        shouldClearOnNextInput = true;
    }
}
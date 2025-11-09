package ma.ensaf.test02;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import ma.ensaf.test02.R;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private TextView tvResult;
    private TextView tvOperation;

    private String currentNumber = "";
    private double firstNumber = 0.0;
    private String operator = "";
    private boolean isNewOperation = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

       
        tvResult = findViewById(R.id.tvResult);
        tvOperation = findViewById(R.id.tvOperation);

        // Boutons numériques
        setupNumberButton(R.id.btn0);
        setupNumberButton(R.id.btn1);
        setupNumberButton(R.id.btn2);
        setupNumberButton(R.id.btn3);
        setupNumberButton(R.id.btn4);
        setupNumberButton(R.id.btn5);
        setupNumberButton(R.id.btn6);
        setupNumberButton(R.id.btn7);
        setupNumberButton(R.id.btn8);
        setupNumberButton(R.id.btn9);

       
        findViewById(R.id.btnAdd).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onOperatorClick("+");
            }
        });

        findViewById(R.id.btnSubtract).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onOperatorClick("-");
            }
        });

        findViewById(R.id.btnMultiply).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onOperatorClick("×");
            }
        });

        findViewById(R.id.btnDivide).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onOperatorClick("÷");
            }
        });

        findViewById(R.id.btnPercent).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onOperatorClick("%");
            }
        });

        
        findViewById(R.id.btnDot).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onDotClick();
            }
        });

       
        findViewById(R.id.btnEquals).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onEqualsClick();
            }
        });

       
        findViewById(R.id.btnClear).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClearClick();
            }
        });

        
        findViewById(R.id.btnDelete).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onDeleteClick();
            }
        });
    }

    
    private void setupNumberButton(int buttonId) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onNumberClick((Button) v);
            }
        });
    }

    
    private void onNumberClick(Button button) {
        if (isNewOperation) {
            currentNumber = "";
            isNewOperation = false;
        }

        currentNumber += button.getText().toString();
        tvResult.setText(currentNumber);
    }

    
    private void onDotClick() {
        if (isNewOperation) {
            currentNumber = "0";
            isNewOperation = false;
        }

        if (!currentNumber.contains(".")) {
            currentNumber += ".";
            tvResult.setText(currentNumber);
        }
    }

    
    private void onOperatorClick(String op) {
        if (!currentNumber.isEmpty()) {
            if (!operator.isEmpty()) {
                // Si un opérateur existe déjà, calculer d'abord
                onEqualsClick();
            }

            try {
                firstNumber = Double.parseDouble(currentNumber);
            } catch (NumberFormatException e) {
                firstNumber = 0.0;
            }

            operator = op;
            tvOperation.setText(firstNumber + " " + operator);
            isNewOperation = true;
        } else if (!operator.isEmpty()) {
            // Changer l'opérateur si on vient de le saisir
            operator = op;
            tvOperation.setText(firstNumber + " " + operator);
        }
    }

   
    private void onEqualsClick() {
        if (!currentNumber.isEmpty() && !operator.isEmpty()) {
            double secondNumber = 0.0;
            try {
                secondNumber = Double.parseDouble(currentNumber);
            } catch (NumberFormatException e) {
                secondNumber = 0.0;
            }

            double result = 0.0;
            boolean error = false;

            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "×":
                    result = firstNumber * secondNumber;
                    break;
                case "÷":
                    if (secondNumber != 0.0) {
                        result = firstNumber / secondNumber;
                    } else {
                        tvResult.setText("Erreur");
                        tvOperation.setText("Division par zéro");
                        error = true;
                    }
                    break;
                case "%":
                    result = firstNumber % secondNumber;
                    break;
            }

            if (!error) {
               
                tvOperation.setText(firstNumber + " " + operator + " " + secondNumber + " =");

                // Formater le résultat (enlever les décimales inutiles)
                if (result % 1.0 == 0.0) {
                    currentNumber = String.valueOf((int) result);
                } else {
                    currentNumber = String.valueOf(result);
                }

                tvResult.setText(currentNumber);
                operator = "";
                isNewOperation = true;
            }
        }
    }

    
    private void onClearClick() {
        currentNumber = "";
        firstNumber = 0.0;
        operator = "";
        isNewOperation = true;
        tvResult.setText("0");
        tvOperation.setText("");
    }

    
    private void onDeleteClick() {
        if (!currentNumber.isEmpty()) {
            currentNumber = currentNumber.substring(0, currentNumber.length() - 1);
            if (currentNumber.isEmpty()) {
                tvResult.setText("0");
            } else {
                tvResult.setText(currentNumber);
            }}}}



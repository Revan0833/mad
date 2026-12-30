package com.example.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button b1,b2,b3,b4,b5,b6,b7,b8,b9,b0;
    Button bdot,bcl,bplus,bminus,bmulti,bdiv,beql;

    EditText ET_Result;

    Float v1, v2;

    Boolean add = false, sub = false;
    Boolean multi = false, div = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        b1 = findViewById(R.id.num1);
        b2 = findViewById(R.id.num2);
        b3 = findViewById(R.id.num3);
        b4 = findViewById(R.id.num4);
        b5 = findViewById(R.id.num5);
        b6 = findViewById(R.id.num6);
        b7 = findViewById(R.id.num7);
        b8 = findViewById(R.id.num8);
        b9 = findViewById(R.id.num9);
        b0 = findViewById(R.id.num0);

        bdot = findViewById(R.id.btn_dot);
        bcl = findViewById(R.id.btn_clr);

        bplus = findViewById(R.id.btn_add);
        bminus = findViewById(R.id.btn_minus);
        bmulti = findViewById(R.id.btn_multi);
        bdiv = findViewById(R.id.btn_div);
        beql = findViewById(R.id.btn_eql);

        ET_Result = findViewById(R.id.input);

        b1.setOnClickListener(v -> ET_Result.append("1"));
        b2.setOnClickListener(v -> ET_Result.append("2"));
        b3.setOnClickListener(v -> ET_Result.append("3"));
        b4.setOnClickListener(v -> ET_Result.append("4"));
        b5.setOnClickListener(v -> ET_Result.append("5"));
        b6.setOnClickListener(v -> ET_Result.append("6"));
        b7.setOnClickListener(v -> ET_Result.append("7"));
        b8.setOnClickListener(v -> ET_Result.append("8"));
        b9.setOnClickListener(v -> ET_Result.append("9"));
        b0.setOnClickListener(v -> ET_Result.append("0"));

        bdot.setOnClickListener(v -> {
            if (!ET_Result.getText().toString().contains(".")) {
                ET_Result.append(".");
            }
        });

        // Clear button
        bcl.setOnClickListener(v -> {
            ET_Result.setText("");
            add = sub = multi = div = false;
        });

        // Addition
        bplus.setOnClickListener(v -> {
            v1 = Float.parseFloat(ET_Result.getText().toString());
            add = true;
            ET_Result.setText("");
        });

        // Subtraction
        bminus.setOnClickListener(v -> {
            v1 = Float.parseFloat(ET_Result.getText().toString());
            sub = true;
            ET_Result.setText("");
        });

        // Multiplication
        bmulti.setOnClickListener(v -> {
            v1 = Float.parseFloat(ET_Result.getText().toString());
            multi = true;
            ET_Result.setText("");
        });

        // Division
        bdiv.setOnClickListener(v -> {
            v1 = Float.parseFloat(ET_Result.getText().toString());
            div = true;
            ET_Result.setText("");
        });

        // Equal button
        beql.setOnClickListener(v -> {

            v2 = Float.parseFloat(ET_Result.getText().toString());

            if (add) {
                ET_Result.setText(String.valueOf(v1 + v2));
                add = false;
            }

            if (sub) {
                ET_Result.setText(String.valueOf(v1 - v2));
                sub = false;
            }

            if (multi) {
                ET_Result.setText(String.valueOf(v1 * v2));
                multi = false;
            }

            if (div) {
                if (v2 != 0) {
                    ET_Result.setText(String.valueOf(v1 / v2));
                } else {
                    ET_Result.setText("Cannot divide by zero");
                }
                div = false;
            }
        });

    }
}
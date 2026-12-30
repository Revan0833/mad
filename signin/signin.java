package com.example.signup;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.*;
import android.view.View;

public class Signin extends AppCompatActivity
{
    EditText username, password;
    Button login;

    String reguser, regpass;
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signin);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        login = findViewById(R.id.login);

        Bundle b = getIntent().getExtras();
        reguser = b.getString("username");
        regpass = b.getString("password");

        login.setOnClickListener(new View.OnClickListener()
        {
            public void onClick(View v)
            {
                String user = username.getText().toString();
                String pass = password.getText().toString();

                if (reguser.equals(user) && regpass.equals(pass))
                {
                    Toast.makeText(Signin.this,
                            "Successful Login",
                            Toast.LENGTH_SHORT).show();

                    Intent i = new Intent(Signin.this, Welcome.class);
                    startActivity(i);
                }
                else
                {
                    count++;

                    if (count == 2)
                    {
                        Toast.makeText(Signin.this,
                                "Failed Login Attempts",
                                Toast.LENGTH_SHORT).show();

                        login.setEnabled(false);
                    }
                    else
                    {
                        Toast.makeText(Signin.this,
                                "Login Failed",
                                Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}


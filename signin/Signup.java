package com.example.signup;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.*;
import android.view.View;

public class Signup extends AppCompatActivity
{
    EditText username, password;
    Button signup;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        signup = findViewById(R.id.signup);

        signup.setOnClickListener(new View.OnClickListener()
        {
            public void onClick(View v)
            {
                String user = username.getText().toString();
                String pass = password.getText().toString();

                if (user.isEmpty())
                {
                    Toast.makeText(Signup.this,
                            "Enter Username", Toast.LENGTH_SHORT).show();
                }
                else if (pass.length() < 8 ||
                        !pass.matches(".*[A-Z].*") ||
                        !pass.matches(".*[a-z].*") ||
                        !pass.matches(".*[0-9].*") ||
                        !pass.matches(".*[^a-zA-Z0-9].*"))
                {
                    Toast.makeText(Signup.this,
                            "Invalid Password", Toast.LENGTH_SHORT).show();
                }
                else
                {
                    Intent i = new Intent(Signup.this, Signin.class);

                    Bundle b = new Bundle();
                    b.putString("username", user);
                    b.putString("password", pass);

                    i.putExtras(b);
                    startActivity(i);
                }
            }
        });
    }
}

package com.example.eliyasproject;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    Button information;
    Button Questions;
    Button LogIn;
    Button SignUp;
    Button Guest;
    Button Contact;
    public static final String myPref = "MyPref";
    public static final String Visible = "KeyVisibility";
    SharedPreferences sharedPreferences;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sharedPreferences = getApplicationContext().getSharedPreferences("MyPref" , 0);
        setContentView(R.layout.activity_main);
        information= (Button) findViewById(R.id.info);
        information.setOnClickListener(this);
        Questions = (Button) findViewById(R.id.Qa);
        Questions.setOnClickListener(this);
        LogIn = (Button) findViewById(R.id.login);
        LogIn.setOnClickListener(this);
        SignUp = (Button) findViewById(R.id.signup);
        SignUp.setOnClickListener(this);
        Guest = (Button) findViewById(R.id.guest);
        Guest.setOnClickListener(this);
        Contact = (Button) findViewById(R.id.call);
        Contact.setOnClickListener(this);


        information.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent info = new Intent(MainActivity.this,OurInfo.class);
                startActivity(info);
            }
        });
    }

    @Override
    public void onClick(View view) {
        int viewId = view.getId();

        if(viewId == Questions.getId()){
            Intent intent = new Intent(MainActivity.this, QA.class);
            startActivity(intent);
        }
        if (viewId == information.getId()){
            Intent intent = new Intent(MainActivity.this, OurInfo.class);
            startActivity(intent);
        }
        if (viewId == LogIn.getId()){
            Intent intent = new Intent(MainActivity.this, LogIn.class);
            startActivity(intent);
        }
        if (viewId == SignUp.getId()){
            Intent intent = new Intent(MainActivity.this, SignUp.class);
            startActivity(intent);
        }
        if (viewId == Contact.getId()){
            Intent intent = new Intent(MainActivity.this, ContactUs.class);
            startActivity(intent);
        }
        if (viewId == Guest.getId()){
            Intent intent = new Intent(MainActivity.this, AfterLoginSignupGuest.class);
            startActivity(intent);
            sharedPreferences = getApplicationContext().getSharedPreferences("MyPref", 0);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean("Visible",false);
            editor.apply();
        }
    }

}
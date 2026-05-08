package com.example.eliyasproject;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class LogIn extends AppCompatActivity{
    Button logIn;
    FirebaseAuth mAuth;
    EditText etMail;
    EditText etPass;
    SharedPreferences sharedPreferences;
    public static final String myPref = "MyPref";
    public static final String Visible = "KeyVisibility";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_in);
        mAuth=FirebaseAuth.getInstance();
        logIn = (Button) findViewById(R.id.login_btn);
        etMail = (EditText)findViewById(R.id.etMail);
        etPass = (EditText)findViewById(R.id.etPass);
        Button StartButton = (Button) findViewById(R.id.login_btn);
        sharedPreferences=getSharedPreferences("MyPref", 0);
        SharedPreferences.Editor editor =sharedPreferences.edit();
        editor.putBoolean("Visible",false);
        editor.apply();

        StartButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editor.putBoolean("Visible" , true);
                editor.apply();

                mAuth.signInWithEmailAndPassword(etMail.getText().toString(), etPass.getText().toString())
                        .addOnCompleteListener(LogIn.this, new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                if (task.isSuccessful()) {
                                    startActivity(new Intent(LogIn.this,AfterLoginSignupGuest.class));
                                } else {
                                    Toast.makeText(LogIn.this, "login failed :(", Toast.LENGTH_SHORT).show();
                                }
                            }
                        });
            }
        });
    }
}
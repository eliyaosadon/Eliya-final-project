package com.example.eliyasproject;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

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
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class SignUp extends AppCompatActivity {
    EditText FullName;
    EditText Mail;
    EditText UserName;
    EditText Password;
    Button SignUp;
    SharedPreferences sharedPreferences;
    FirebaseAuth mAuth;
    public static final String myPref = "MyPref";
    public static final String Visible = "KeyVisibility";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);
        FullName = (EditText) findViewById(R.id.editTextPersonName);
        mAuth=FirebaseAuth.getInstance();
        Mail = (EditText) findViewById(R.id.editTextEmailAddress);
        UserName = (EditText) findViewById(R.id.editTextUserName);
        Password = (EditText) findViewById(R.id.editTextPassword);
        SignUp = (Button) findViewById(R.id.SIGNUP);
        sharedPreferences = getSharedPreferences("MyPref", 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("Visible", false);
        editor.apply();

        SignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editor.putBoolean("Visible", true);
                editor.apply();
            }

            public void signupviafirebase () {
                mAuth.createUserWithEmailAndPassword(Mail.getText().toString(), Password.getText().toString())
                        .addOnCompleteListener(SignUp.this, new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                if (task.isSuccessful()) {
                                    FirebaseDatabase database = FirebaseDatabase.getInstance();
                                    DatabaseReference myRef = database.getReference("UsersDB/" + FirebaseAuth.getInstance().getUid());
                                    //User user = new User(שם משתמשת סיסמא);
                                    //myRef.setValue(user);
                                    startActivity(new Intent(SignUp.this, LogIn.class));
                                } else {
                                    Toast.makeText(SignUp.this, "Register Failed :(", Toast.LENGTH_LONG).show();
                                }
                            }
                        });
            }
        });

    }
}
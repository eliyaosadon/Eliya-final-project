package com.example.eliyasproject;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class AfterLoginSignupGuest extends AppCompatActivity implements View.OnClickListener {
    Button Coins;
    Button VCFER;       //צפייה בשערי מט''ח עדכניים- Viewing Current Foreign Exchange Rates
    Button HotDeals;
    Button BPM;         //ניהול תיק עסקי- Business Portfolio management
    Button CP;          //התקדמות מטבע- Currency Progress
    SharedPreferences sharedPreferences;
    public static final String Visible = "KeyVisibility";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_after_login_signup_guest);
        Coins = (Button) findViewById(R.id.coins);
        Coins.setOnClickListener(this);
        VCFER = (Button) findViewById(R.id.VCFER);
        VCFER.setOnClickListener(this);
        HotDeals = (Button) findViewById(R.id.HotDeals);
        HotDeals.setOnClickListener(this);
        BPM = (Button) findViewById(R.id.BPM);
        BPM.setOnClickListener(this);
        CP = (Button) findViewById(R.id.CP);
        CP.setOnClickListener(this);
        sharedPreferences = getApplicationContext().getSharedPreferences("MyPref" , 0);

        boolean LoggedInState = sharedPreferences.getBoolean("Visible", false);
        Toast.makeText(this, " " + LoggedInState, Toast.LENGTH_SHORT).show();
        if(!LoggedInState) {
            VCFER.setVisibility(View.GONE);
            BPM.setVisibility(View.GONE);
        }


}
    public void onClick(View view) {
        int viewId = view.getId();

        if(viewId == Coins.getId()){
            Intent intent = new Intent(AfterLoginSignupGuest.this, Coins.class);
            startActivity(intent);
        }
        if (viewId == VCFER.getId()){
            Intent intent = new Intent(AfterLoginSignupGuest.this, ViewingCurrentForeign.class);
            startActivity(intent);
        }
        if (viewId == HotDeals.getId()){
            Intent intent = new Intent(AfterLoginSignupGuest.this, HotDeals.class);
            startActivity(intent);
        }
        if (viewId == BPM.getId()){
            Intent intent = new Intent(AfterLoginSignupGuest.this, BusinessPortfolioManagement.class);
            startActivity(intent);
        }
        if (viewId == CP.getId()){
            Intent intent = new Intent(AfterLoginSignupGuest.this, CurrencyProgress.class);
            startActivity(intent);
        }
    }

    }
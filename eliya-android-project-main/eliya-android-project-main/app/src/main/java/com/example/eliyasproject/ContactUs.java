package com.example.eliyasproject;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

public class ContactUs extends AppCompatActivity implements View.OnClickListener  {
    ImageButton SMS;
    ImageButton Mail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_us);
        SMS = (ImageButton) findViewById(R.id.SMS);
        SMS.setOnClickListener(this);
        Mail = (ImageButton) findViewById(R.id.Mail);
        Mail.setOnClickListener(this);

    }
//    public void sendMail(){
//
//    }

    @Override
    public void onClick(View view) {
        int viewId = view.getId();
        if(viewId == SMS.getId()){
            Intent intent = new Intent(ContactUs.this, com.example.eliyasproject.SMS.class);
            startActivity(intent);
        }
        if(viewId == Mail.getId()){
            Intent intent = new Intent(ContactUs.this, Email.class);
            startActivity(intent);
        }

    }
}
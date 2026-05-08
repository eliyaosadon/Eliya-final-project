package com.example.eliyasproject;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class Email extends AppCompatActivity {
    EditText etSub,etMess;
    Button btnGo;
    String stAdr="eliaosadon@gmail.com",stSubj="",stText="";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_email);
        etSub=(EditText) findViewById(R.id.etSub);
        etMess=(EditText) findViewById(R.id.etMess);
        btnGo=(Button) findViewById(R.id.btnGo);
        btnGo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                stSubj=etSub.getText().toString();
                stText=etMess.getText().toString();
                if (stSubj.equals("") || stText.equals(""))
                {
                    return;
                }
                sendMail();
            }
        });
    }

    public void sendMail() {
        String[] TO = {stAdr};
        Intent emailIntent = new Intent(Intent.ACTION_SEND);
        emailIntent.setData(Uri.parse("mailto:"));
        emailIntent.setType("text/plain");
        emailIntent.putExtra(Intent.EXTRA_EMAIL, TO);
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, stSubj);
        emailIntent.putExtra(Intent.EXTRA_TEXT, stText);
        try
        {
            startActivity(Intent.createChooser(emailIntent, "send mail..."));
            finish();
        }
        catch (android.content.ActivityNotFoundException ex)
        {
            Toast.makeText(this, "There is no email client installed.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()){

            case 1:
                finish();
                return true;
            case 2:
                moveTaskToBack(true);
                android.os.Process.killProcess(android.os.Process.myPid());
                System.exit(1);
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater=getMenuInflater();
        int test = 1;
        inflater.inflate(test,menu);
        return true;
    }
}
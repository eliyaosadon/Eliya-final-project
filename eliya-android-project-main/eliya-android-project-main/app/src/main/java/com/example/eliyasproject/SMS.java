package com.example.eliyasproject;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.content.DialogInterface;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class SMS extends AppCompatActivity {

    EditText etMess;
    Button btnGo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sms);
        etMess=(EditText) findViewById(R.id.etMess);
        btnGo=(Button) findViewById(R.id.btnGo);
        ActivityCompat.requestPermissions(SMS.this, new String[]{Manifest.permission.SEND_SMS}, 1);
    }

    public void go(View view) {
        String phoneNumber="0538252283";
        String sms=etMess.getText().toString();
        if (sms.equals(""))
        {
            Toast.makeText(this, "הכנס הודעה!", Toast.LENGTH_SHORT).show();
        }
        else
        {
            SmsManager smsManager = SmsManager.getDefault();
            smsManager.sendTextMessage(phoneNumber,null,sms,null,null);
            goBuild();
        }
    }

    public void goBuild() {
        AlertDialog ad;
        AlertDialog.Builder adb;
        adb=new AlertDialog.Builder(this);
        adb.setTitle("ההודעה נשלחה!!!");
        adb.setMessage("ההודעה נשלחה נחזור אליך בהקדם האפשרי, תודה!");
        adb.setCancelable(false);
        adb.setNegativeButton("שליחת הודעה נוספת", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                etMess.setText("");
            }
        });
        adb.setNeutralButton("חזרה לדף הקודם", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                finish();
            }
        });
        ad=adb.create();
        ad.show();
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
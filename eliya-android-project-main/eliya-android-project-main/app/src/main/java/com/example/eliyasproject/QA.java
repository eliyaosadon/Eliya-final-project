package com.example.eliyasproject;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class QA extends AppCompatActivity {

    Button bt;
    TextView tv;

    InputStream is;
    InputStreamReader isr;
    BufferedReader br;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qa);

        tv = (TextView) findViewById(R.id.tv);

        try {
            is = getResources().openRawResource(R.raw.qa);
            isr = new InputStreamReader(is);
            br = new BufferedReader(isr);
            String temp = "", all = "";
            while ((temp = br.readLine()) != null)
                all += temp + "\n";

            tv.setText(all);
            br.close();
        }
        catch (FileNotFoundException e){
            e.printStackTrace();
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
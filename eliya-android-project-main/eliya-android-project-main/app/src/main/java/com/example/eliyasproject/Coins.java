package com.example.eliyasproject;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
public class Coins extends AppCompatActivity implements View.OnClickListener {
    private Button buttonname;
    private TextView text;
    private EditText amount;

    private AutoCompleteTextView autoCompleteTextViewFrom;
    private AutoCompleteTextView autoCompleteTextViewTo;

    private static ArrayList<String> coinList = new ArrayList<String>();

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_coins);

        buttonname = (Button)findViewById(R.id.buttonCoins);

        text = (TextView)findViewById(R.id.textViewCoins);

        amount = (EditText)findViewById(R.id.coinAmount);

        autoCompleteTextViewFrom = (AutoCompleteTextView)findViewById(R.id.autoCompleteTextViewFrom);
        autoCompleteTextViewTo = (AutoCompleteTextView)findViewById(R.id.autoCompleteTextViewTo);

        CoinData coinData = new CoinData();
        try {
            coinData.setAllCoins(this,coinList,autoCompleteTextViewFrom, autoCompleteTextViewTo);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        buttonname.setOnClickListener(v ->
        {
            try {
                changeCoins();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

    }

    private void changeCoins() throws Exception {
        CoinData coinData = new CoinData();
        coinData.getDataVariable(autoCompleteTextViewFrom.getText().toString(), autoCompleteTextViewTo.getText().toString(), Double.parseDouble(amount.getText().toString()), this, text);
    }

    @Override
    public void onClick(View view) {

    }
}

package com.example.eliyasproject;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class CurrencyRVModal {
    private String name;
    private String symbol;
    private double price;
    private double change1H;
    private double change24H;

    public CurrencyRVModal(String name, String symbol, double price, double change1H, double change24H) {
        this.name = name;
        this.symbol = symbol;
        this.price = price;
        this.change1H = change1H;
        this.change24H = change24H;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getChange1H() {
        return change1H;
    }

    public void setChange1H(double change1H) {
        this.change1H = change1H;
    }

    public double getChange24H() {
        return change24H;
    }

    public void setChange24H(double change24H) {
        this.change24H = change24H;
    }


}


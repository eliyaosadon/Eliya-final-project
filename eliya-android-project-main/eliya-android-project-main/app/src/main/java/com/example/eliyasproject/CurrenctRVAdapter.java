package com.example.eliyasproject;



import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class CurrenctRVAdapter extends RecyclerView.Adapter<CurrenctRVAdapter.ViewHolder> {
    private ArrayList<CurrencyRVModal> currencyRVModalArrayList;
    private Context context;
    private static DecimalFormat df2 = new DecimalFormat("#.##");
    private static DecimalFormat df3 = new DecimalFormat("#.###");

    public CurrenctRVAdapter(ArrayList<CurrencyRVModal> currencyRVModalArrayList, Context context) {
        this.currencyRVModalArrayList = currencyRVModalArrayList;
        this.context = context;
    }

    public void filterList(ArrayList<CurrencyRVModal> filteredList){
        currencyRVModalArrayList = filteredList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CurrenctRVAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.currency_rv_item,parent,false);
        return new CurrenctRVAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CurrenctRVAdapter.ViewHolder holder, int position) {
        CurrencyRVModal currencyRVModal = currencyRVModalArrayList.get(position);
        holder.currencyNameTV.setText(currencyRVModal.getName());
        holder.symbolTV.setText(currencyRVModal.getSymbol());
        holder.rateTV.setText("$ "+df2.format(currencyRVModal.getPrice()));
        holder.change1HTV.setText(df3.format(currencyRVModal.getChange1H())+" %");
        holder.change24HTV.setText(df3.format(currencyRVModal.getChange24H())+" %");
        if(currencyRVModal.getChange1H()>0){
            holder.change1HTV.setTextColor(Color.GREEN);
        }
        if(currencyRVModal.getChange1H()<0){
            holder.change1HTV.setTextColor(Color.RED);
        }


        if(currencyRVModal.getChange24H()>0){
            holder.change24HTV.setTextColor(Color.GREEN);
        }
        if(currencyRVModal.getChange24H()<0){
            holder.change24HTV.setTextColor(Color.RED);
        }


    }



    @Override
    public int getItemCount() {
        return currencyRVModalArrayList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView currencyNameTV,symbolTV,rateTV,change1HTV,change24HTV;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            currencyNameTV = itemView.findViewById(R.id.idTVCurrencyName);
            symbolTV = itemView.findViewById(R.id.idTVSymbol);
            rateTV = itemView.findViewById(R.id.idTVCurrencyRate);
            change1HTV = itemView.findViewById(R.id.idTVCurrency1hChange);
            change24HTV = itemView.findViewById(R.id.idTVCurrency24hChange);
        }
    }

}


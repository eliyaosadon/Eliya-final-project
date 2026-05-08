package com.example.eliyasproject;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;


import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class CoinData {

    public void getDataVariable(String coinFrom,String coinTo, Double amount, Context context, TextView textView) throws Exception {
        RequestQueue queue = Volley.newRequestQueue(context);

        try {
            String u1 = "https://raw.githubusercontent.com/avivmaman/eliya-json/main/data.json";
            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, u1, null, new Response.Listener<JSONObject>() {
                @Override
                public void onResponse(JSONObject response) {
                    try {
                        JSONObject data = response.getJSONObject("data");
                        JSONObject coinFromObj = data.getJSONObject(coinFrom);
                        Double valueFrom = coinFromObj.getDouble("value");
                        JSONObject coinToObj = data.getJSONObject(coinTo);
                        Double valueTo = coinToObj.getDouble("value");
                        Double total = (amount / valueFrom) * valueTo;
                        textView.setText(Double.toString(total));
                        Log.d("CONVERT",Double.toString(total) );
                    }catch (Exception e){
                        Log.e("Error", e.getMessage());
                    }
                }
            }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    Log.e("Error", error.getMessage());
                }
            }){
                @Override
                public Map<String, String> getHeaders() throws AuthFailureError {
                    HashMap<String,String> headers = new HashMap<>();
//                    headers.put("X-CMC_PRO_API_KEY","fd03972a-faa5-48df-8da4-f22bb1ea3888");
                    return headers;
                }
            };;
            queue.add(jsonObjectRequest);
        }catch (Exception e){
            Log.e("ERROR", e.getMessage());
            throw e;
        }
    }

    public void setAllCoins(Context context, ArrayList<String> list, AutoCompleteTextView textView, AutoCompleteTextView textView2) throws Exception {
        RequestQueue queue = Volley.newRequestQueue(context);

        try {
            String u1 = "https://raw.githubusercontent.com/avivmaman/eliya-json/main/data.json";
            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, u1, null, new Response.Listener<JSONObject>() {
                @Override
                public void onResponse(JSONObject response) {
                    try {
                        JSONObject data = response.getJSONObject("data");
                        Iterator<String> keys = data.keys();

                        while(keys.hasNext()) {
                            String key = keys.next();
                            if (data.get(key) instanceof JSONObject) {
                                list.add(key);
                            }
                        }
                        ArrayAdapter<String> adapter = new ArrayAdapter<String>(context,android.R.layout.simple_dropdown_item_1line, list);
                        textView.setThreshold(1);//will start working from first character
                        textView.setAdapter(adapter);//setting the adapter data into the AutoCompleteTextView
                        textView.setTextColor(Color.RED);

                        ArrayAdapter<String> adapter2 = new ArrayAdapter<String>(context,android.R.layout.simple_dropdown_item_1line, list);
                        textView2.setThreshold(1);//will start working from first character
                        textView2.setAdapter(adapter2);//setting the adapter data into the AutoCompleteTextView
                        textView2.setTextColor(Color.RED);
                    }catch (Exception e){
                        Log.e("Error", e.getMessage());
                    }
                }
            }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    Log.e("Error", error.getMessage());
                }
            }){
                @Override
                public Map<String, String> getHeaders() throws AuthFailureError {
                    HashMap<String,String> headers = new HashMap<>();
//                    headers.put("X-CMC_PRO_API_KEY","fd03972a-faa5-48df-8da4-f22bb1ea3888");
                    return headers;
                }
            };;
            queue.add(jsonObjectRequest);
        }catch (Exception e){
            Log.e("ERROR", e.getMessage());
            throw e;
        }
    }
}

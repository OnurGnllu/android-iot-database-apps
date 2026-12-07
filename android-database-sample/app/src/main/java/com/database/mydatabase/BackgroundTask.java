package com.database.mydatabase;


import android.os.StrictMode;
import android.util.Log;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class BackgroundTask extends android.os.AsyncTask<String, String, String>{
    private String  tc;
    private String  kisi_name;
    private String  kisi_surname;
    private String name = "onur";
    private String name2;
    @Override
    protected String doInBackground(String... urls) {
        try{
            Class.forName("com.mysql.jdbc.Driver");
            StrictMode.ThreadPolicy policy =
                    new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);
            Connection con= DriverManager.getConnection(
                    "jdbc:mysql://192.168.56.1:3306/giris_sistemi","onur","12345");
            Statement stmt=con.createStatement();
            ResultSet rs=stmt.executeQuery("select *from kisiler where kisi_name like '"+name+"'");
            while(rs.next()){
                this.kisi_name = rs.getString("kisi_name");

            }

        }catch(Exception e){
            e.printStackTrace();
            this.kisi_name = e.toString();
        }
        return kisi_name;
    }

    protected void onPreExecute() {
        name2 = this.kisi_name;
    }

    @Override
    protected void onPostExecute(String s) {

        Log.d("deneme","kisi_name");
    }

    public String getName() {
        return kisi_name;
    }
}
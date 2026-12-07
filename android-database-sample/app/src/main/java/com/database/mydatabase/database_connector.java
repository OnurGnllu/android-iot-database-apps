package com.database.mydatabase;

import android.os.StrictMode;

import java.sql.*;
public class database_connector {
    private String  tc;
    private String  kisi_name;
    private String  kisi_surname;

    database_connector(){

    }
    database_connector(String name) {
        try{
            Class.forName("com.mysql.jdbc.Driver");
            StrictMode.ThreadPolicy policy =
                    new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);
            Connection con=DriverManager.getConnection(
                    "jdbc:mysql://192.168.56.1:3306/giris_sistemi","onur","12345");
            Statement stmt=con.createStatement();
            ResultSet rs=stmt.executeQuery("select *from kisiler where kisi_name like '"+name+"'");
            while(rs.next()){
                this.tc = rs.getString("kisi_tckimlik");
                this.kisi_name = rs.getString("kisi_name");
                this.kisi_surname = rs.getString("kisi_surname");
            }
        }
        catch(Exception e){
         e.printStackTrace();
         this.kisi_name = e.toString();
        }

    }
    public String[] getAll(){
        String[] abc = new String[3];
        abc[0] = this.kisi_name;
        abc[1] = this.tc;
        abc[2] = this.kisi_surname;
        return abc;


    }
    public String getTc(){
        return this.tc;
    }
    public String getKisi_name(){
        return this.kisi_name;
    }
    public String getKisi_surname(){
        return this.kisi_surname;
    }
}
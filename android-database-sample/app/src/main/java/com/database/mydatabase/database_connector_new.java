package com.database.mydatabase;
import android.os.AsyncTask;

import java.sql.*;


public class database_connector_new extends AsyncTask<String, Void, Void> {
    private static final String url = "jdbc:mysql://192.168.56.1:3306/giris_sistemi";
    private static final String username = "onur";
    private static final String password = "12345";
    private String  tc;
    private String  kisi_name;
    private String  kisi_surname;
    String name = "onur";
    String name2 ;
    @Override
        protected Void doInBackground(String... params) {
        try {
            Class.forName("com.mysql.jdbc.Driver").newInstance();
            Connection conn = DriverManager.getConnection(url, username,
                    password);
            Statement stmt = conn.createStatement();
            String sql = "select *from kisiler where kisi_name like '"+name+"'";
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                this.tc = rs.getString("kisi_tckimlik");
                this.kisi_name = rs.getString("kisi_name");
                this.kisi_surname = rs.getString("kisi_surname");
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.kisi_name = e.toString();
        }
        return null;
    }

    @Override
    protected void onPostExecute(Void unused) {
        super.onPostExecute(unused);
        name2 = this.kisi_name;
    }

    public String getKisi_name() {
        return kisi_name;
    }
}
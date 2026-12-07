package com.database.mydatabase;


import java.sql.*;
class mainfordebug{
    public static void main(String args[]) throws SQLException, ClassNotFoundException{
        database_connector_new person3 = new database_connector_new();
        people_class person1 = new people_class("seref can");
        people_class person2= new people_class("omel");
        person3.doInBackground();
        System.out.println(person1.getKisi_name());
        System.out.println(person2.getKisi_name());
        System.out.println(person3.getKisi_name());


    }
}
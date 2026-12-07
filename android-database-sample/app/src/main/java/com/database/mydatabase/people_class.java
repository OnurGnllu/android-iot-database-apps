package com.database.mydatabase;
public class people_class {
    private String  tc;
    private String  kisi_name;
    private String  kisi_surname;

    public people_class() {
    }

    public people_class(String tc, String kisi_name, String kisi_surname) {
        this.tc = tc;
        this.kisi_name = kisi_name;
        this.kisi_surname = kisi_surname;
    }

    public people_class(String name){
        database_connector database_connector = new database_connector(name);
        this.tc = database_connector.getTc();
        this.kisi_name = database_connector.getKisi_name();
        this.kisi_surname = database_connector.getKisi_surname();

    }

    public String getTc() {
        return tc;
    }

    public String getKisi_name() {
        return kisi_name;
    }

    public String getKisi_surname() {
        return kisi_surname;
    }

    public String[] getAll() {
        String[] abc = new String[3];
        abc[0] = this.kisi_name;
        abc[1] = this.tc;
        abc[2] = this.kisi_surname;
        return abc;
    }
}

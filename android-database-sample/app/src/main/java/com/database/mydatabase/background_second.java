package com.database.mydatabase;
import android.widget.TextView;

public class background_second extends android.os.AsyncTask<String, String, String>{
    public TextView goster_Text;

    @Override
    protected String doInBackground(String... strings) {
        goster_Text.setText("arka planda devam ediyor");
        
        return null;
    }


    protected void onPostExecute(String string) {

        goster_Text.setText("arka plan tamam");
    }
}

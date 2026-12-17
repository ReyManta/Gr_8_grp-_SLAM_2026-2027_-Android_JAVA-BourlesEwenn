package com.example.applimenu;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class AjoutEchantillon extends Activity {
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ajout_echantillon);
        Button buttonQuitter = (Button)findViewById(R.id.listeButtonQuitter);
        buttonQuitter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub
                finish();  //fermeture de la fenêtre
            }
        });
    }
}

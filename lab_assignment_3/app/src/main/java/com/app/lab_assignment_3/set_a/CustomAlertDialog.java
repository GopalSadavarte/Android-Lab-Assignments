package com.app.lab_assignment_3.set_a;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

//import com.app.lab_assignment_3.R;
import com.app.lab_assignment_3.MainActivity;

public class CustomAlertDialog extends AppCompatActivity implements View.OnClickListener{

    Button backToMainBtn,alertBtn;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_custom_alert);

        alertBtn = findViewById(R.id.displayBtn);
        backToMainBtn = findViewById(R.id.backToMainBtn);

        alertBtn.setOnClickListener(this);
        backToMainBtn.setOnClickListener(this);
    }

    public void onClick(View v){
        Button btn = (Button) v;
        if(v.equals(alertBtn)){

            final Dialog d = new Dialog(this);
            d.setContentView(R.layout.custom_alert_dialog);
            d.create();
            d.show();

        }

        if(v.equals(backToMainBtn)){
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        }
    }
}

package com.app.lab_assignment_3.set_a;


import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.app.lab_assignment_3.MainActivity;
//import com.app.lab_assignment_3.R;

//. Create an Android application that demonstrate the Alert Dialog.
public class AlertDialogDemonstrate extends AppCompatActivity implements View.OnClickListener, DialogInterface.OnClickListener{

    Button confirm,alert,back;
    Intent intent;
    protected void onCreate(Bundle b){
        super.onCreate(b);
      setContentView(R.layout.activity_alert_dialog);

        confirm = findViewById(R.id.confirmDialogBtn);
        back = findViewById(R.id.backToMainBtn);
        alert = findViewById(R.id.alertDialogBtn);
        confirm.setOnClickListener(this);

    }
    public void onClick(View v){
       Button btn = (Button) v;
       if(btn.equals(alert)){
           new AlertDialog.Builder(this)
                   .setCancelable(true)
                   .setNegativeButton("ok",this)
                   .setMessage("This is alert demonstration!")
                   .create()
                   .show();
           return;

       }

       if(btn.equals(confirm)){
           new AlertDialog.Builder(this)
                   .setNegativeButton("No",this)
                   .setPositiveButton("Yes",this)
                   .setCancelable(true)
                   .setMessage("This is confirmation dialog!")
                   .create()
                   .show();
           return;
       }
       if(btn.equals(back)){
           intent = new Intent(this, MainActivity.class);
           startActivity(intent);
       }
    }

    public void onClick(DialogInterface dialog,int which){
            dialog.dismiss();
    }
}

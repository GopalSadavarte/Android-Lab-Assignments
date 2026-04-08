/*B) Create an Android Application to find the factorial of a number and Display the Result
on Alert Box.  */
package com.app.practical_slips.slip2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.app.practical_slips.MainActivity;
import com.app.practical_slips.R;


public class Factorial extends AppCompatActivity  {
    Button btn,exit;
    EditText editText;

    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_factorial);

        btn = findViewById(R.id.findBtn);
        editText = findViewById(R.id.inputNumField);
        exit = findViewById(R.id.exitBtn);
        exit.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                Intent i = new Intent(Factorial.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });

        btn.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                String str = editText.getText().toString();
                try{
                    int num = Integer.parseInt(str);
                    long fact = 1;
                    for(int i = 1;i<=num;i++){
                        fact*=i;
                    }
                   new AlertDialog.Builder(Factorial.this).setMessage("Factorial of "+num+" is "+fact).setCancelable(true).create().show();

                }catch (Exception e){
                    Toast.makeText(Factorial.this,"Please enter valid number!!",Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}

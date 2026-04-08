/*A) Create an Android Application to accept a number and display the
multiplication table. (Use table Layout) */
package com.app.practical_slips.slip9;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.app.practical_slips.MainActivity;
import com.app.practical_slips.R;

public class MultiplicationTable extends AppCompatActivity implements View.OnClickListener {

    TableLayout tableLayout;
    EditText textField;
    Button calculateBtn,back;

    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_multiplication_table);

        tableLayout = findViewById(R.id.tableLayout);
        textField = findViewById(R.id.inputField);
        calculateBtn = findViewById(R.id.calculateBtn);
        back = findViewById(R.id.backToMainBtn);

        calculateBtn.setOnClickListener(this);
        back.setOnClickListener(this);

    }

    public void onClick(View v){
        if(v.equals(calculateBtn)){
            String text = textField.getText().toString();
            if(text.isEmpty()){
                new AlertDialog.Builder(this).setMessage("Please,enter a valid number!").setCancelable(true).create().show();
                return;
            }

            int num = Integer.parseInt(text);

            for(int i=1;i<=10;i++){
                int result = i*num;
                TableRow row = new TableRow(this);
                TextView view = new TextView(this);
                view.setText(String.valueOf(result));
                row.addView(view);
                tableLayout.addView(row);
            }
        }

        if(v.equals(back)){
            startActivity(new Intent(this, MainActivity.class));
            finish();
        }
    }
}

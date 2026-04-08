/*A) Create a Simple Application that performs Arithmetic Operations.   */
package com.app.practical_slips.slip3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.app.practical_slips.MainActivity;
import com.app.practical_slips.R;

public class Arithmetic extends AppCompatActivity implements View.OnClickListener{
    Button add,subtract,multiply,divide,back;
    EditText t1,t2;
    TextView result;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_arithmetic);

        add = findViewById(R.id.additionBtn);
        subtract = findViewById(R.id.subtractionBtn);
        divide = findViewById(R.id.divisionBtn);
        multiply = findViewById(R.id.multiplyBtn);
        back = findViewById(R.id.backToMainBtn);

        t1=findViewById(R.id.firstField);
        t2=findViewById(R.id.secondField);

        result = findViewById(R.id.resultTextView);

        add.setOnClickListener(this);
        subtract.setOnClickListener(this);
        multiply.setOnClickListener(this);
        divide.setOnClickListener(this);
        back.setOnClickListener(this);

    }

    public void onClick(View v){
        if(!v.equals(back))
        {
            try {
                double num1 = Double.parseDouble(t1.getText().toString());
                double num2 = Double.parseDouble(t2.getText().toString());
                double res;
                String showResultText = null;

                if(v.equals(add)){
                    res = num1+num2;
                    showResultText="Addition :"+res;
                }
                if(v.equals(subtract)){
                    res = num1-num2;
                    showResultText = "Subtraction :"+res;
                }
                if(v.equals(multiply)){
                    res = num1*num2;
                    showResultText  = "Multiplication :"+res;
                }
                if(v.equals(divide)){
                    res = num1/num2;
                    showResultText = "Division :"+res;
                }

                result.setText(showResultText);

            }catch(NumberFormatException e){
                Toast.makeText(this,"Please,enter valid number!!",Toast.LENGTH_SHORT).show();
            }
        }else{
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        }
    }
}

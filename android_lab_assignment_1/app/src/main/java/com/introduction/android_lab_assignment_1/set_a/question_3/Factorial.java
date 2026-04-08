package com.introduction.android_lab_assignment_1.set_a.question_3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.introduction.android_lab_assignment_1.MainActivity;
import com.introduction.android_lab_assignment_1.R;

public class Factorial extends AppCompatActivity implements View.OnClickListener {
    Button calculate,backToMainBtn;
    EditText textField;
    Intent intent;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_factorial_set_a_question_3);

        calculate = findViewById(R.id.calculateBtn);
        backToMainBtn=findViewById(R.id.backToMain);

        textField=findViewById(R.id.factorialField);
        calculate.setOnClickListener(this);
        backToMainBtn.setOnClickListener(this);

    }

    public void onClick(View v){
        Button btn = (Button) v;
       if(btn.equals(calculate)){
           try {
                intent = new Intent(this, ShowResultedFactorial.class);
               int val = Integer.parseInt(textField.getText().toString());
               intent.putExtra("number",val);
               startActivity(intent);
               finish();
           }catch (Exception e){
               Toast.makeText(this,"Invalid number..!",Toast.LENGTH_SHORT).show();
           }
       }
       if(btn.equals(backToMainBtn)){
           intent = new Intent(this, MainActivity.class);
           startActivity(intent);
           finish();
       }
    }
}

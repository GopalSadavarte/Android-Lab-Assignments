package com.introduction.android_lab_assignment_1.set_a.question_4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.introduction.android_lab_assignment_1.MainActivity;
import com.introduction.android_lab_assignment_1.R;

public class Arithmetic extends AppCompatActivity implements View.OnClickListener{
    Button subtract,addition,multiply,divide,back;
    TextView textView;
    EditText editText1,editText2;
    Intent intent;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_arithmetic_set_a_question_4);

        subtract=findViewById(R.id.subtractBtn);
        addition=findViewById(R.id.additionBtn);
        multiply=findViewById(R.id.multiplyBtn);
        divide=findViewById(R.id.divideBtn);
        textView=findViewById(R.id.resultView);

        editText1 = findViewById(R.id.firstNumber);
        editText2 = findViewById(R.id.secondNumber);

        back = findViewById(R.id.backToMain);

        back.setOnClickListener(this);

        subtract.setOnClickListener(this);
        multiply.setOnClickListener(this);
        divide.setOnClickListener(this);
        addition.setOnClickListener(this);
    }

    public void onClick(View v){
        Button b=(Button) v;
        double num1 =Double.parseDouble(editText1.getText().toString());
        double num2 = Double.parseDouble(editText2.getText().toString());
        double result = 0;

        if(b.equals(back)){
            intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        }
        if(b.equals(addition)){
            result = num1+num2;
        }
        if(b.equals(subtract)){
            result=num1-num2;
        }
        if(b.equals(multiply)){
            result=num1*num2;
        }
        if(b.equals(divide)){
            if(num2 == 0){
                Toast.makeText(this,"Second number not should be zero!!",Toast.LENGTH_SHORT).show();
                return;
            }
            result=num1/num2;
        }

        textView.setText(String.valueOf(result));
    }
}

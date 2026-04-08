package com.introduction.android_lab_assignment_1.set_a.question_3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.introduction.android_lab_assignment_1.MainActivity;
import com.introduction.android_lab_assignment_1.R;

public class ShowResultedFactorial extends AppCompatActivity implements View.OnClickListener{
    EditText resultTextField,numberTextField;
    Button backToMainBtn,backPrevious;
    Intent intent;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_show_factorial_set_a_question_3);
        Intent factNumberIntent = getIntent();
        int number = factNumberIntent.getIntExtra("number",0);
        int fact = 1;
        for (int i=1;i<=number;i++){
            fact*=i;
        }
        resultTextField = findViewById(R.id.factorialResultField);
        numberTextField=findViewById(R.id.textField);
        backPrevious=findViewById(R.id.backToBtn);
        backToMainBtn=findViewById(R.id.backToMain);

        resultTextField.setText(String.valueOf(fact));
        numberTextField.setText(String.valueOf(number));

        backPrevious.setOnClickListener(this);
        backToMainBtn.setOnClickListener(this);

    }

    public void onClick(View v){
        Button btn = (Button) v;
        if(btn.equals(backPrevious)){
            intent=new Intent(this, Factorial.class);
        }
        if(btn.equals(backToMainBtn)){
            intent=new Intent(this, MainActivity.class);
        }
        startActivity(intent);
    }
}

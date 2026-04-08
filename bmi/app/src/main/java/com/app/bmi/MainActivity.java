package com.app.bmi;


import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    Button calculateBtn;
    EditText heightFeet,heightInch,weight;
    TextView result;
    LinearLayout layout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        calculateBtn = findViewById(R.id.calculateBtn);
        heightFeet = findViewById(R.id.editHeightFit);
        heightInch = findViewById(R.id.editHeightInch);
        weight = findViewById(R.id.editWeight);
        result = findViewById(R.id.resultTextView);
        layout = findViewById(R.id.main);

        calculateBtn.setOnClickListener(this);
    }

    @SuppressLint("ResourceAsColor")
    public void onClick(View v){
        int heightInches = Integer.parseInt(heightInch.getText().toString());
        int heightFits = Integer.parseInt(heightFeet.getText().toString());
        int w  = Integer.parseInt(weight.getText().toString());

        int totalInches = heightInches+heightFits*12;
        double totalCm = totalInches * 2.53;

        double miter = totalCm/100;
        double bmi = w/(miter*miter);

        if(bmi >25){
            result.setText("You're Overweight!");
            layout.setBackgroundColor(R.color.red);
        }else if(bmi<18){
            result.setText("You're Underweight!");
            layout.setBackgroundColor(R.color.yellow);
        }else{
            result.setText("You're Healthy!");
            layout.setBackgroundColor(R.color.green);
        }
    }
}
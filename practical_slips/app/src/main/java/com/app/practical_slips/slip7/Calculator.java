/*B) Create a Simple calculator. (Use Linear Layout) */
package com.app.practical_slips.slip7;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.app.practical_slips.MainActivity;
import com.app.practical_slips.R;

public class Calculator extends AppCompatActivity  {
    EditText textField;
    Button one,two,three,four,five,six,seven,eight,nine,zero,dot,plus,minus,divide,multiply,modulas,cancel,back,equal;
    String expression="",operator="",percent="";
    int count = 0;


    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_calculator);
        back = findViewById(R.id.backToMainBtn);
        back.setOnClickListener(v->{
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        one = findViewById(R.id.one);
        two = findViewById(R.id.two);
        three = findViewById(R.id.three);
        four= findViewById(R.id.four);
        five = findViewById(R.id.five);
        six = findViewById(R.id.six);
        seven = findViewById(R.id.seven);
        eight= findViewById(R.id.eight);
        nine= findViewById(R.id.nine);
        zero= findViewById(R.id.zero);
        plus= findViewById(R.id.plus);
        minus= findViewById(R.id.minus);
        divide= findViewById(R.id.divide);
        multiply= findViewById(R.id.multiply);
        modulas= findViewById(R.id.modulas);
        cancel=findViewById(R.id.ac);
        equal = findViewById(R.id.equal);
        dot = findViewById(R.id.dot);
        textField = findViewById(R.id.outputField);

        one.setOnClickListener(v->operation(v,"1"));
        two.setOnClickListener(v->operation(v,"2"));
        three.setOnClickListener(v->operation(v,"3"));
        four.setOnClickListener(v->operation(v,"4"));
        five.setOnClickListener(v->operation(v,"5"));
        six.setOnClickListener(v->operation(v,"6"));
        seven.setOnClickListener(v->operation(v,"7"));
        eight.setOnClickListener(v->operation(v,"8"));
        nine.setOnClickListener(v->operation(v,"9"));
        zero.setOnClickListener(v->operation(v,"0"));
        multiply.setOnClickListener(v->operation(v,"*"));
        plus.setOnClickListener(v->operation(v,"+"));
        minus.setOnClickListener(v->operation(v,"-"));
        divide.setOnClickListener(v->operation(v,"/"));
        modulas.setOnClickListener(v->operation(v,"%"));
        cancel.setOnClickListener(v->operation(v,"ac"));
        equal.setOnClickListener(v->operation(v,"="));
        dot.setOnClickListener(v->operation(v,"."));
    }


    private void operation(View v,String val){
        switch (val){
            case "+":
            case "-":
            case "*":
            case "/":
                operator = val;
                expression += val;
                break;
            case "%":
                if(count == 2){
                    percent = val;
                }else{
                    percent = "";
                }
                expression += percent;
                break;
            case "ac":
                expression = "";
                operator = "";
                count = 0;
                break;
            case "=":
                evaluate();
                break;
            default:
                expression += val;
                if(count == 0){
                    count = 1;
                }else{
                    count = 2;
                }
        }
        textField.setText(expression);
    }

    private void evaluate(){
        double result = 0.0000;
        double num1;
        double num2;
        String num2Text;

        switch (operator){
            case "+":
                 num1 = Double.parseDouble(expression.split("\\+")[0]);
                 num2Text= expression.split("\\+")[1];
                 num2 = Double.parseDouble(num2Text.contains("%")?num2Text.replace("%",""):num2Text);
                if(percent.isEmpty()){
                    result = num1 + num2;
                }else{
                    result = num1 + (num1 * num2 / 100);
                }
               break;
            case "-":
                num1 = Double.parseDouble(expression.split("-")[0]);
                num2Text= expression.split("-")[1];
                num2 = Double.parseDouble(num2Text.contains("%")?num2Text.replace("%",""):num2Text);
                if(percent.isEmpty()){
                    result = num1 - num2;
                }else{
                    result = num1 - (num1 * num2 / 100);
                }
                break;
            case "*":
                num1 = Double.parseDouble(expression.split("\\*")[0]);
                num2Text= expression.split("\\*")[1];
                num2 = Double.parseDouble(num2Text.contains("%")?num2Text.replace("%",""):num2Text);
                if(percent.isEmpty()){
                    result = num1 * num2;
                }else{
                    result = num1 * (num1 * num2 / 100);
                }
                break;
            case "/":
                num1 = Double.parseDouble(expression.split("/")[0]);
                num2Text= expression.split("/")[1];
                num2 = Double.parseDouble(num2Text.contains("%")?num2Text.replace("%",""):num2Text);
                if(percent.isEmpty()){
                    result = num1 / num2;
                }else{
                    result = num1 / (num1 * num2 / 100);
                }
                break;
        }
        expression = ""+result;
    }
}

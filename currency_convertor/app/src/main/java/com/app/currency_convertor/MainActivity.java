package com.app.currency_convertor;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener, Runnable{

    EditText india,unitedNations,europe;
    Button one,two,three,four,five,six,seven,eight,nine,zero,clear,cancel,dot;
    Thread t;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        india = findViewById(R.id.inputField);
        unitedNations = findViewById(R.id.usdField);
        europe=findViewById(R.id.eurField);

        one = findViewById(R.id.oneBtn);
        two = findViewById(R.id.twoBtn);
        three = findViewById(R.id.threeBtn);
        four = findViewById(R.id.fourBtn);
        five = findViewById(R.id.fiveBtn);
        six = findViewById(R.id.sixBtn);
        seven = findViewById(R.id.sevenBtn);
        eight = findViewById(R.id.eightBtn);
        nine = findViewById(R.id.nineBtn);
        zero = findViewById(R.id.zeroBtn);
        clear = findViewById(R.id.clearBtn);
        cancel = findViewById(R.id.cancel_button);
        dot = findViewById(R.id.dotBtn);

        Button[] buttons = {one,two,three,four,five,six,seven,eight,nine,zero,clear,cancel,dot};
        for(Button button:buttons) {
            button.setOnClickListener(this);
        }

        india.setText("0");
        europe.setText("0");
        unitedNations.setText("0");
        t=new Thread(this);
    }

    public void onClick(View v){
        Button button = (Button) v;
        if(button.equals(clear)){
            String text = india.getText().toString();
            if(!text.isEmpty()){
                StringBuilder str = new StringBuilder(text);
                str.deleteCharAt(text.length()-1);
                india.setText(str.toString());
            }else{
                india.setText("0");
            }
//            t.start();
            calculate();
            return;
        }

        if(button.equals(cancel)){
            india.setText("0");
            europe.setText("0");
            unitedNations.setText("0");
            return;
        }

        String text = button.getText().toString();
        String inputText = india.getText().toString();
        if("123456789".contains(text) && !inputText.equals("0")){
            inputText=inputText+text;
        }else{
            inputText=text;
        }
        india.setText(inputText);
        calculate();
//       t.start();
    }

    private void calculate(){
        double inr = Double.parseDouble(india.getText().toString());
        double usd = 80*inr;
        double euro= 60*inr;

        europe.setText(String.valueOf(euro));
        unitedNations.setText(String.valueOf(usd));
    }

    public void run(){
       try {
           Thread.sleep(500);
           if(!india.getText().toString().equals("0"))
           {
               calculate();
               t.interrupt();
           }
       }catch (Exception e){
           //
       }
    }
}
/*A) Create an Android Application that will change color of the College Name on click of Push
Button and change the font size, font style of text view using xml.*/

package com.app.practical_slips.slip2;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.app.practical_slips.MainActivity;
import com.app.practical_slips.R;

public class ChangeColor extends AppCompatActivity implements View.OnClickListener {

    TextView displayTextView;
    Button red,green,blue,purple,yellow,back;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_change_color);

        displayTextView = findViewById(R.id.displayText);
        red = findViewById(R.id.redBtn);
        green = findViewById(R.id.greenBtn);
        blue = findViewById(R.id.blueBtn);
        purple = findViewById(R.id.purpleBtn);
        yellow = findViewById(R.id.yellowBtn);
        back = findViewById(R.id.exitBtn);

        red.setOnClickListener(this);
        green.setOnClickListener(this);
        blue.setOnClickListener(this);
        purple.setOnClickListener(this);
        yellow.setOnClickListener(this);
        back.setOnClickListener(this);
    }

    public void onClick(View v){
        if(v.equals(red)){
            displayTextView.setTextColor(Color.RED);
        }
        if(v.equals(green)){
            displayTextView.setTextColor(Color.GREEN);
        }
        if(v.equals(blue)){
            displayTextView.setTextColor(Color.BLUE);
        }
        if(v.equals(yellow)){
            displayTextView.setTextColor(Color.YELLOW);
        }
        if(v.equals(purple)){
            displayTextView.setTextColor(Color.parseColor("purple"));
        }

        if(v.equals(back)){
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        }
    }
}

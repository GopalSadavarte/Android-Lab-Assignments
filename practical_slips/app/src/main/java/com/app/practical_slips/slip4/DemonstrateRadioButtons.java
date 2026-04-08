/*A) Create an Android Application that Demonstrate Radio Button */
package com.app.practical_slips.slip4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.app.practical_slips.MainActivity;
import com.app.practical_slips.R;
import java.util.HashMap;


public class DemonstrateRadioButtons extends AppCompatActivity implements RadioGroup.OnCheckedChangeListener {
    RadioButton male,female,yes,no;
    TextView outputView;
    RadioGroup g1,g2;
    HashMap<String,Boolean> resultMap;
    Button back;

    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_radio_button);

        male = findViewById(R.id.maleBtn);
        female = findViewById(R.id.femaleBtn);
        yes = findViewById(R.id.yesBtn);
        no = findViewById(R.id.noBtn);
        outputView = findViewById(R.id.showOutputView);
        back = findViewById(R.id.backToMainBtn);

        back.setOnClickListener(v->{
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        });

         g1 = findViewById(R.id.firstGroup);
         g2 = findViewById(R.id.secondGroup);

        g1.setOnCheckedChangeListener(this);
        g2.setOnCheckedChangeListener(this);

        resultMap = new HashMap<>();

        resultMap.put("male",true);
        resultMap.put("female",false);
        resultMap.put("yes",true);
        resultMap.put("no",false);
    }

  public void onCheckedChanged(RadioGroup g,int id){
        if (g.equals(g1)){
            resultMap.replace("male", id == male.getId());
            resultMap.replace("female",id == female.getId());
        }
        if (g.equals(g2)){
            resultMap.replace("yes",id == yes.getId());
            resultMap.replace("no",id == no.getId());
        }
        String show = "Male :"+resultMap.get("male")+"\n"+"Female :"+resultMap.get("female")+"\n"+"Yes :"+resultMap.get("yes")+"\n"+"No :"+resultMap.get("no");
        outputView.setText(show);
  }

}


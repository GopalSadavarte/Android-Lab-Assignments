package com.introduction.android_lab_assignment_1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.introduction.android_lab_assignment_1.set_a.question_1.ActivityLifeCycle;
import com.introduction.android_lab_assignment_1.set_a.question_2.IntentPassing;
import com.introduction.android_lab_assignment_1.set_a.question_3.Factorial;
import com.introduction.android_lab_assignment_1.set_a.question_4.Arithmetic;
import com.introduction.android_lab_assignment_1.set_b.question_1.StudentDetailsForm;
import com.introduction.android_lab_assignment_1.set_b.question_2.LoginWithoutDB;
import com.introduction.android_lab_assignment_1.set_b.question_3.VerticalScrollView;
import com.introduction.android_lab_assignment_1.set_c.question_1.Calculator;
import com.introduction.android_lab_assignment_1.set_c.question_2.CurrencyConvertor;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener,View.OnClickListener{
    Button btn;
    Spinner spinner1,spinner2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        setSpinner();
        btn = findViewById(R.id.navigate_btn);
        btn.setOnClickListener(this);
    }

    private void setSpinner(){

        //main spinner to select a set.
        spinner1 = findViewById(R.id.action_bar_spinner);

        ArrayAdapter<CharSequence> arrayAdapter = ArrayAdapter.createFromResource(this,R.array.drop_down_menus, android.R.layout.simple_spinner_item);

        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spinner1.setAdapter(arrayAdapter);

        spinner1.setOnItemSelectedListener(this);

        //sub spinner to select a question number
        spinner2 = findViewById(R.id.sub_spinner);

        ArrayAdapter<CharSequence> arrayAdapter1 = ArrayAdapter.createFromResource(this,R.array.set_a_menus, android.R.layout.simple_spinner_item);

        arrayAdapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spinner2.setAdapter(arrayAdapter1);
    }
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
      String item = parent.getItemAtPosition(position).toString();
      int menus;
      switch (item){
          case "Set A":
              menus=R.array.set_a_menus;
              break;
          case "Set B":
              menus = R.array.set_b_menus;
              break;
          case "Set C":
              menus = R.array.set_c_menus;
              break;
          default:
              menus = 1;
              break;
      }
        ArrayAdapter<CharSequence> arrayAdapter1 = ArrayAdapter.createFromResource(this,menus, android.R.layout.simple_spinner_item);

        arrayAdapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spinner2.setAdapter(arrayAdapter1);
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
        // Do nothing
    }

    @Override
    public void onClick(View v){
        String mainMenuItem = spinner1.getSelectedItem().toString();
        String subMenuItem = spinner2.getSelectedItem().toString().substring(0,2);
        Intent navigator = null;
        switch (mainMenuItem){
            case "Set A":
               switch (subMenuItem){
                   case "Q1":
                       navigator = new Intent(this, ActivityLifeCycle.class);
                       break;
                   case "Q2":
                       navigator = new Intent(this, IntentPassing.class);
                       break;
                   case "Q3":
                       navigator = new Intent(this, Factorial.class);
                       break;
                   case "Q4":
                       navigator = new Intent(this, Arithmetic.class);
                       break;
               }
                break;
            case "Set B":
                switch (subMenuItem){
                    case "Q1":
                        navigator = new Intent(this, StudentDetailsForm.class);
                        break;
                    case "Q2":
                        navigator = new Intent(this, LoginWithoutDB.class);
                        break;
                    case "Q3":
                        navigator = new Intent(this, VerticalScrollView.class);
                        break;
                }
                break;
            case "Set C":
                switch (subMenuItem){
                    case "Q1":
                        navigator = new Intent(this, Calculator.class);
                        break;
                    case "Q2":
                        navigator = new Intent(this, CurrencyConvertor.class);
                        break;
                }
                break;
        }
        startActivity(navigator);
    }
}
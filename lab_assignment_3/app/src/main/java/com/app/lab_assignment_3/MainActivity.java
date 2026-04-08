package com.app.lab_assignment_3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.app.lab_assignment_3.set_a.AlertDialogDemonstrate;
import com.app.lab_assignment_3.set_a.CustomAlertDialog;
import com.app.lab_assignment_3.set_a.Factorial;
import com.app.lab_assignment_3.set_a.MergeTwoList;
import com.app.lab_assignment_3.set_b.AlertDialogWithFriendsName;
import com.app.lab_assignment_3.set_b.DatePickerDemonstrate;
import com.app.lab_assignment_3.set_b.TimePickerDemonstrate;
import com.app.lab_assignment_3.set_c.AgeCalculator;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener,View.OnClickListener{

    Spinner mainSpinner,subSpinner;
    ArrayAdapter<CharSequence> adapter;
    Button navigator;
    Intent intent;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        mainSpinner=findViewById(R.id.spinner);
        subSpinner=findViewById(R.id.spinner1);
        navigator=findViewById(R.id.navigate_btn);

        mainSpinner.setOnItemSelectedListener(this);
        navigator.setOnClickListener(this);

        createAdapterView(R.array.main_menu);

        mainSpinner.setAdapter(adapter);

    }

    public void onClick(View v){
        String mainItem = mainSpinner.getSelectedItem().toString();
        String subItem = subSpinner.getSelectedItem().toString().substring(0,2);

        switch (mainItem){
            case "Set A":
                switch (subItem){
                    case "Q1":
                        intent = new Intent(this, AlertDialogDemonstrate.class);
                        break;
                    case "Q2":
                        intent = new Intent(this, MergeTwoList.class);
                        break;
                    case "Q3":
                        intent=new Intent(this, CustomAlertDialog.class);
                        break;
                    case "Q4":
                        intent=new Intent(this, Factorial.class);
                        break;
                }
                break;
            case "Set B":
                switch (subItem){
                    case "Q1":
                        intent=new Intent(this, AlertDialogWithFriendsName.class);
                        break;
                    case "Q2":
                        intent=new Intent(this, DatePickerDemonstrate.class);
                        break;
                    case "Q3":
                        intent=new Intent(this, TimePickerDemonstrate.class);
                        break;
                }
                break;
            case "Set C":
                intent = new Intent(this, AgeCalculator.class);
                break;
        }
        startActivity(intent);
        finish();
    }

    public void onItemSelected(AdapterView parent, View v,int n,long l){
       String item = parent.getSelectedItem().toString();
       switch (item){
           case "Set A":
               createAdapterView(R.array.set_a);
               break;
           case "Set B":
               createAdapterView(R.array.set_b);
               break;
           case "Set C":
               createAdapterView(R.array.set_c);
               break;
       }
       subSpinner.setAdapter(adapter);
    }

    public void onNothingSelected(AdapterView v){
        //do nothing
    }

    private void createAdapterView(int id){
        adapter = ArrayAdapter.createFromResource(this,id, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
    }
}
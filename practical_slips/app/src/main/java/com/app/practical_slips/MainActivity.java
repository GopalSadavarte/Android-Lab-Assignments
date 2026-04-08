package com.app.practical_slips;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.app.practical_slips.slip1.ActivityLifeCycle;
import com.app.practical_slips.slip1.DemonstrateDatePicker;
import com.app.practical_slips.slip10.GreetUser;
import com.app.practical_slips.slip10.GridViewDemo;
import com.app.practical_slips.slip2.ChangeColor;
import com.app.practical_slips.slip2.Factorial;
import com.app.practical_slips.slip3.Arithmetic;
import com.app.practical_slips.slip3.GetMessage;
import com.app.practical_slips.slip4.DemonstrateListView;
import com.app.practical_slips.slip4.DemonstrateRadioButtons;
import com.app.practical_slips.slip5.TimePickerDemo;
import com.app.practical_slips.slip5.VerticalScrollViewDemo;
import com.app.practical_slips.slip6.ContextMenuDemo;
import com.app.practical_slips.slip6.ImageSwitcher;
import com.app.practical_slips.slip7.Calculator;
import com.app.practical_slips.slip7.MergeTwoList;
import com.app.practical_slips.slip8.CustomListView;
import com.app.practical_slips.slip9.LayoutWithSpinner;
import com.app.practical_slips.slip9.MultiplicationTable;

public class MainActivity extends AppCompatActivity implements View.OnClickListener, AdapterView.OnItemSelectedListener{

    Spinner main,sub;
    Button navigator;
    ArrayAdapter<CharSequence> adapter;
    Intent intent;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        main = findViewById(R.id.spinner1);
        sub = findViewById(R.id.spinner2);
        navigator=findViewById(R.id.navigateBtn);

        main.setOnItemSelectedListener(this);
        navigator.setOnClickListener(this);

        adapter = ArrayAdapter.createFromResource(this,R.array.main_menus, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        main.setAdapter(adapter);
        main.setSelected(true);
    }

    public void onClick(View v){
        String mainMenu = main.getSelectedItem().toString();
        String subMenu = sub.getSelectedItem().toString().substring(0,2);

        switch (mainMenu){
            case "Slip 1":
                switch (subMenu){
                    case "Q1":
                        intent=new Intent(this, ActivityLifeCycle.class);
                        break;
                    case "Q2":
                        intent = new Intent(this, DemonstrateDatePicker.class);
                }
                break;
            case "Slip 2":
                switch (subMenu){
                    case "Q1":
                        intent = new Intent(this, ChangeColor.class);
                        break;
                    case "Q2":
                        intent = new Intent(this, Factorial.class);
                }
                break;
            case "Slip 3":
                switch (subMenu){
                    case "Q1":
                        intent = new Intent(this, Arithmetic.class);
                        break;
                    case "Q2":
                        intent = new Intent(this, GetMessage.class);
                }
                break;
            case "Slip 4":
                switch (subMenu){
                    case "Q1":
                        intent = new Intent(this, DemonstrateRadioButtons.class);
                        break;
                    case "Q2":
                        intent = new Intent(this, DemonstrateListView.class);
                }
                break;
            case "Slip 5":
                switch(subMenu){
                    case "Q1":
                        intent = new Intent(this, VerticalScrollViewDemo.class);
                        break;
                    case "Q2":
                        intent = new Intent(this, TimePickerDemo.class);
                }
                break;
            case "Slip 6":
                switch (subMenu){
                    case "Q1":
                        intent = new Intent(this, ImageSwitcher.class);
                        break;
                    case "Q2":
                        intent = new Intent(this, ContextMenuDemo.class);
                }
                break;
            case "Slip 7":
                switch (subMenu){
                    case "Q1":
                        intent = new Intent(this, MergeTwoList.class);
                        break;
                    case "Q2":
                        intent = new Intent(this, Calculator.class);
                }
                break;
            case "Slip 8":
                intent = new Intent(this, CustomListView.class);
                break;
            case "Slip 9":
                switch (subMenu){
                    case "Q1":
                        intent = new Intent(this, MultiplicationTable.class);
                        break;
                    case "Q2":
                        intent = new Intent(this, LayoutWithSpinner.class);
                }
                break;
            case "Slip 10":
                switch (subMenu){
                    case "Q1":
                        intent = new Intent(this, GreetUser.class);
                        break;
                    case "Q2":
                        intent = new Intent(this, GridViewDemo.class);
                }
        }
        startActivity(intent);
        finish();
    }
    public void onItemSelected(AdapterView av,View v,int n,long l){
        String item = main.getSelectedItem().toString();
        switch (item){
            case "Slip 1":
                setAdapterView(R.array.sub_menus_slip1);
                break;
            case "Slip 2":
                setAdapterView(R.array.sub_menus_slip2);
                break;
            case "Slip 3":
                setAdapterView(R.array.sub_menus_slip3);
                break;
            case "Slip 4":
                setAdapterView(R.array.sub_menus_slip4);
                break;
            case "Slip 5":
                setAdapterView(R.array.sub_menus_slip5);
                break;
            case "Slip 6":
                setAdapterView(R.array.sub_menus_slip6);
                break;
            case "Slip 7":
                setAdapterView(R.array.sub_menus_slip7);
                break;
            case "Slip 8":
                setAdapterView(R.array.sub_menus_slip8);
                break;
            case "Slip 9":
                setAdapterView(R.array.sub_menus_slip9);
                break;
            case "Slip 10":
                setAdapterView(R.array.sub_menus_slip10);
        }
    }

    private void setAdapterView(int id){
        adapter=ArrayAdapter.createFromResource(this,id, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sub.setAdapter(adapter);
    }

    public void onNothingSelected(AdapterView v){}
}
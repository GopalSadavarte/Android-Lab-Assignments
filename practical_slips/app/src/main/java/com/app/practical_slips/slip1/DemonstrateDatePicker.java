/*B) Create an Android Application that Demonstrate DatePicker and DatePickerDialog. */

package com.app.practical_slips.slip1;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.app.practical_slips.MainActivity;
import com.app.practical_slips.R;
import java.util.Calendar;
import java.util.Date;

public class DemonstrateDatePicker extends AppCompatActivity implements View.OnClickListener,DatePicker.OnDateChangedListener,DatePickerDialog.OnDateSetListener{
    Button display,end,showDialog;
    DatePicker datePicker;
    TextView displayTextView;
    String date;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_date_picker);

        display = findViewById(R.id.displayBtn);
        showDialog = findViewById(R.id.showDialogBtn);
        end = findViewById(R.id.endBtn);
        datePicker = findViewById(R.id.datePicker);
        displayTextView = findViewById(R.id.selectedDateTextView);

        Calendar calendar = Calendar.getInstance();
        int d= calendar.get(Calendar.DATE);
        int m = calendar.get(Calendar.MONTH);
        int y = calendar.get(Calendar.YEAR);

        date = d+"/"+m+"/"+y;

        datePicker.init(y, m, d,this);

        display.setOnClickListener(this);
        showDialog.setOnClickListener(this);
        end.setOnClickListener(this);
    }

    public void onClick(View v){
        if(v.equals(display)){
            String s = "Selected Date :"+date;
            displayTextView.setText(s);
        }

        if(v.equals(end)){
            Intent i = new Intent(this, MainActivity.class);
            startActivity(i);
            finish();
        }

        if(v.equals(showDialog)){
            DatePickerDialog datePickerDialog = new DatePickerDialog(this);
            datePickerDialog.setOnDateSetListener(this);
            datePickerDialog.show();
        }
    }
    public void onDateChanged(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
        date=dayOfMonth+"/"+monthOfYear+"/"+year;
    }
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        date=dayOfMonth+"/"+month+"/"+year;
        display.performClick();
    }
}

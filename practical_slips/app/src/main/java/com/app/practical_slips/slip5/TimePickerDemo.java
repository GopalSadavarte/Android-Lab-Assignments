/*B) Create an Android Application that Demonstrate TimePicker and display
Selected Time on TextView. */
package com.app.practical_slips.slip5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TimePicker;
import androidx.appcompat.app.AppCompatActivity;
import com.app.practical_slips.MainActivity;
import com.app.practical_slips.R;

public class TimePickerDemo extends AppCompatActivity {
    TimePicker timePicker;
    EditText outputField;
    Button back;
    Intent intent;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_time_picker);

        timePicker = findViewById(R.id.timePicker);
        outputField = findViewById(R.id.outputField);
        back = findViewById(R.id.backToMainBtn);

        timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() {
            @Override
            public void onTimeChanged(TimePicker view, int hourOfDay, int minute) {
                String time = hourOfDay+":"+minute;
                outputField.setText(time);
            }
        });

        back.setOnClickListener(v->{
            intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}

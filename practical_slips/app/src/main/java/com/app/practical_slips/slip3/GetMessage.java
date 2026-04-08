/*
B) Create an Android Application that sends the Notification on click of the button and
Display the notification message on second activity. */

package com.app.practical_slips.slip3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.app.practical_slips.R;

public class GetMessage extends AppCompatActivity {
    Button send;
    EditText editText;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_get_message);

        send = findViewById(R.id.sendBtn);
        editText = findViewById(R.id.inputField);

        send.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = editText.getText().toString();
                Intent intent = new Intent(GetMessage.this, ShowMessage.class);
                intent.putExtra("message",message);
                startActivity(intent);
            }
        });
    }
}

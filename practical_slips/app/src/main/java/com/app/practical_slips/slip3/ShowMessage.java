package com.app.practical_slips.slip3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.app.practical_slips.MainActivity;
import com.app.practical_slips.R;

public class ShowMessage extends AppCompatActivity {
    TextView view;
    Button back;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_show_message);

        view=findViewById(R.id.messageView);
        back =findViewById(R.id.backToMainBtn);

        Intent intent = getIntent();
        view.setText(intent.getStringExtra("message"));

        back.setOnClickListener(v->{
            Intent i = new Intent(ShowMessage.this, MainActivity.class);
            startActivity(i);
            finish();
        });

    }
}

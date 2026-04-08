package com.introduction.android_lab_assignment_1.set_a.question_2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.introduction.android_lab_assignment_1.R;

public class IntentPassing extends AppCompatActivity implements View.OnClickListener{
    Button send;
    EditText textField;
    @Override
    protected void onCreate(Bundle saveInstanceState){
        super.onCreate(saveInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_intent_send_set_a_question_2);
         textField = findViewById(R.id.textField);
        send = findViewById(R.id.sendBtn);

        send.setOnClickListener(this);

    }

    public void onClick(View btn){
        Intent intent = new Intent(this,DisplayMessageSendByIntent.class);
        intent.putExtra("message",textField.getText().toString());
        startActivity(intent);
        finishActivity(200);
    }
}


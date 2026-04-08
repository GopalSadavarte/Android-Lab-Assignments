package com.introduction.android_lab_assignment_1.set_a.question_2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.introduction.android_lab_assignment_1.MainActivity;
import com.introduction.android_lab_assignment_1.R;

public class DisplayMessageSendByIntent extends AppCompatActivity implements View.OnClickListener {
    Button backPrevBtn,backMain;
    Intent intent;
    @Override
    protected void onCreate(Bundle saveInstanceState){
        super.onCreate(saveInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_display_send_message_set_a_question_2);

        intent = getIntent();
        String message = intent.getStringExtra("message");
        TextView textView = findViewById(R.id.displayTextView);
        if(message != null){
            textView.setText(message);
        }

        backMain = findViewById(R.id.backToMain);
        backPrevBtn=findViewById(R.id.backPrevious);

        backMain.setOnClickListener(this);
        backPrevBtn.setOnClickListener(this);
    }

    public void onClick(View btn){
        if(btn.equals(backMain)){
            intent = new Intent(this, MainActivity.class);
        }
        if(btn.equals(backPrevBtn)){
            intent = new Intent(this,IntentPassing.class);
        }
        startActivity(intent);
        finish();
    }
}




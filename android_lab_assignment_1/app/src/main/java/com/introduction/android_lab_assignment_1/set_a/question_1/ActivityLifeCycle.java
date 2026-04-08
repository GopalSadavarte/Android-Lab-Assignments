package com.introduction.android_lab_assignment_1.set_a.question_1;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.introduction.android_lab_assignment_1.MainActivity;
import com.introduction.android_lab_assignment_1.R;

public class ActivityLifeCycle extends AppCompatActivity implements View.OnClickListener,DialogInterface.OnClickListener{
    Button backBtn;
    @Override
    protected void onCreate(Bundle saveInstanceState){
        super.onCreate(saveInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activity_life_cycle_set_a_question_1);
        backBtn = findViewById(R.id.backToBtn);
        backBtn.setOnClickListener(this);
    }
    @Override
    protected void onStart(){
        super.onStart();
        Toast.makeText(this,"activity are started!",Toast.LENGTH_SHORT).show();
    }

    @Override
    protected  void onResume(){
        super.onResume();
        Toast.makeText(this,"activity are resume!",Toast.LENGTH_SHORT).show();
    }
    @Override
    protected void onPause(){
        super.onPause();
        Toast.makeText(this,"activity are paused!",Toast.LENGTH_SHORT).show();
    }
    @Override
    protected void onStop(){
        super.onStop();
        Toast.makeText(this,"activity are stop!",Toast.LENGTH_SHORT).show();
    }
    @Override
    protected void onDestroy(){
        super.onDestroy();
        Toast.makeText(this,"activity are destroy!",Toast.LENGTH_SHORT).show();
    }
    @Override
    public void onClick(View v){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Exit App")
                .setMessage("Are you sure you want to exit?")
                .setPositiveButton("Yes", this)
                .setNegativeButton("No",this)
                .show();
    }

    public void onClick(DialogInterface d,int which){
        if(which == DialogInterface.BUTTON_POSITIVE){
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        }
        d.dismiss();
    }
}
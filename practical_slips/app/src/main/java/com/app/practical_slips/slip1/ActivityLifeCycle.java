/*A) Create a Simple Application Which demonstrate Life Cycle of Activity.*/
package com.app.practical_slips.slip1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.app.practical_slips.MainActivity;
import com.app.practical_slips.R;

public class ActivityLifeCycle extends AppCompatActivity {
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_life_cycle);

        Button btn = findViewById(R.id.backToMainBtn);
        btn.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                Intent intent = new Intent(ActivityLifeCycle.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    protected void onResume(){
        super.onResume();
        Toast.makeText(this,"On Resume method are called!",Toast.LENGTH_SHORT).show();
    }

    protected void onPause(){
        super.onPause();
        Toast.makeText(this,"On Pause method are called!",Toast.LENGTH_SHORT).show();
    }
    protected void onStart(){
        super.onStart();
        Toast.makeText(this,"On Start method are called!",Toast.LENGTH_SHORT).show();
    }
    protected void onDestroy(){
        super.onDestroy();
        Toast.makeText(this,"On Destroy method are called!",Toast.LENGTH_SHORT).show();
    }
}

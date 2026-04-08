/*A) Create following Vertical Scroll View Creation in Android.*/
package com.app.practical_slips.slip5;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.app.practical_slips.MainActivity;
import com.app.practical_slips.R;

public class VerticalScrollViewDemo extends AppCompatActivity {
    LinearLayout layout;
    Button btn,back;
    Intent intent;

    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_vertical_scroll_view);
         layout = findViewById(R.id.innerLinearLayout);

        for (int i=0;i<12;i++){
            btn = new Button(this);
            String show ="Button "+(i+1);
            btn.setText(show);
            btn.setPadding(10,0,10,0);
            btn.setTextColor(ContextCompat.getColor(this,R.color.white));
            btn.setBackgroundColor(Color.parseColor("#6F0D80"));
            btn.setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
            btn.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,LinearLayout.LayoutParams.WRAP_CONTENT));
            //OR
            //btn.setTextAppearance(R.style.button_style);
            layout.addView(btn);
        }

        back = findViewById(R.id.backToMainBtn);
        back.setOnClickListener(v->{
            intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}

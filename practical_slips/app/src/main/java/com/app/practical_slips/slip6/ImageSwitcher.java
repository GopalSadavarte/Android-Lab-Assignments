/*A) Create an Android Application to Construct image switcher using setFactory().*/
package com.app.practical_slips.slip6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

import com.app.practical_slips.MainActivity;
import com.app.practical_slips.R;

public class ImageSwitcher extends AppCompatActivity implements View.OnClickListener {
    android.widget.ImageSwitcher switcher;
    Button next,prev,back;
    int position = 0;
    int []images = new int[]{
            R.drawable.img1,
            R.drawable.img2,
            R.drawable.img3,
            R.drawable.img4,
            R.drawable.img5
        };

    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_image_switcher);
        switcher = findViewById(R.id.imageSwitcher);
        next = findViewById(R.id.nextBtn);
        prev = findViewById(R.id.prevBtn);
        back = findViewById(R.id.backToMainBtn);

        //using anonymous class
//        switcher.setFactory(new ViewSwitcher.ViewFactory() {
//            @Override
//            public View makeView() {
//                ImageView view = new ImageView(ImageSwitcher.this);
//                view.setScaleType(ImageView.ScaleType.FIT_CENTER);
//                return view;
//            }
//        });

        //using lambda expression
        switcher.setFactory(() -> {
            ImageView view = new ImageView(this);
            view.setScaleType(ImageView.ScaleType.FIT_CENTER);
            return view;
        });
        switcher.setImageResource(R.drawable.img1);

        next.setOnClickListener(this);
        prev.setOnClickListener(this);
        back.setOnClickListener(this);

    }
    public void onClick(View v){
        if(v.equals(next)){
            position = (position + 1) % images.length;
            switcher.setImageResource(images[position]);
        }

        if(v.equals(prev)){
            position = position != 0 ? position - 1  : images.length - 1;
            switcher.setImageResource(images[position]);
        }

        if (v.equals(back)){
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        }
    }
}

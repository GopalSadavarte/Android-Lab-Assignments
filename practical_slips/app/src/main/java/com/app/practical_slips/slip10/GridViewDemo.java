/*B) Create an Android Application that Demonstrate GridView and Onclick of Item
Display the Toast. */
package com.app.practical_slips.slip10;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import androidx.appcompat.app.AppCompatActivity;
import com.app.practical_slips.R;

public class GridViewDemo extends AppCompatActivity {

    GridView gridView;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_grid_view_demo);

        gridView = findViewById(R.id.gridView);
        String []data=new String[]{"Gopal","Rohan","Rohit","Ganesh"};
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,data);
        gridView.setAdapter(adapter);
    }
}

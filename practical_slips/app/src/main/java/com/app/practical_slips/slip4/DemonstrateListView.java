/*B) Create an Android Application that Demonstrate ListView and Onclick of List
Display the Toast. */
package com.app.practical_slips.slip4;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.app.practical_slips.R;

public class DemonstrateListView extends AppCompatActivity implements AdapterView.OnItemClickListener {
    ListView listView;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_list_view);

        listView = findViewById(R.id.listView);

        String[] items ={"Rohan","Rakesh","Govind","Ganesh","Krishna","Ram"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,items);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener(this);
    }

    public void onItemClick(AdapterView<?> parent, View v, int position, long id){
        String item = parent.getItemAtPosition(position).toString();
        Toast.makeText(this,"You select :"+item,Toast.LENGTH_SHORT).show();
    }
}

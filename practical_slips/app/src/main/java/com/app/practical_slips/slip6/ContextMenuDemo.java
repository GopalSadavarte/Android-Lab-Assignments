/*B) Create an Android Application that Demonstrate ContextMenu. */
package com.app.practical_slips.slip6;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.app.practical_slips.MainActivity;
import com.app.practical_slips.R;
import java.util.Objects;

public class ContextMenuDemo extends AppCompatActivity {
    View view;
    Button back;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_context_menu);

        view = findViewById(R.id.contextMenuView);
        back = findViewById(R.id.backToMainBtn);

        back.setOnClickListener(v->{
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        });
        registerForContextMenu(view);
    }

    public void onCreateContextMenu(ContextMenu menu,View v,ContextMenu.ContextMenuInfo menuInfo){
        super.onCreateContextMenu(menu,v,menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.context_menu,menu);
    }

    public boolean onContextItemSelected(MenuItem item){
        String title = Objects.requireNonNull(item.getTitle()).toString();
        switch (title){
            case "home":
                Toast.makeText(this,"Click 1",Toast.LENGTH_SHORT).show();
                break;
            case "About":
                Toast.makeText(this,"Click 2",Toast.LENGTH_SHORT).show();
                break;
            case "Contact":
                Toast.makeText(this,"Click 3",Toast.LENGTH_SHORT).show();
                break;
            case "Service":
                Toast.makeText(this,"Click 4",Toast.LENGTH_SHORT).show();
                break;
            case "Policy":
                Toast.makeText(this,"Click 5",Toast.LENGTH_SHORT).show();
                break;
            case "Subjects":
                Toast.makeText(this,"Click 6",Toast.LENGTH_SHORT).show();
                break;
        }
        return  true;
    }
}

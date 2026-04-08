/*A) Write an Android code to merge given two Array/List*/
package com.app.practical_slips.slip7;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.app.practical_slips.MainActivity;
import com.app.practical_slips.R;
import java.util.Arrays;
import java.util.stream.Collectors;

public class MergeTwoList extends AppCompatActivity implements View.OnClickListener{

    Button back,merge;
    EditText input1,input2,result;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_merge_list);

        input1 = findViewById(R.id.list1Field);
        input2=findViewById(R.id.list2Field);
        result = findViewById(R.id.list3Field);
        back = findViewById(R.id.backToMainBtn);
        merge = findViewById(R.id.mergeBtn);

        back.setOnClickListener(this);
        merge.setOnClickListener(this);
    }

    public void onClick(View v){

        if(v.equals(back)){
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        }

        if(v.equals(merge)){
            String str = input1.getText().toString() + input2.getText().toString();
            String[]list = str.split(",");
            String sortStrList = Arrays.stream(list).sorted().collect(Collectors.joining(","));
            result.setText(sortStrList);
        }
    }
}

/*A) Create a Simple Application Which Shows Greeting information to User.
 */
package com.app.practical_slips.slip10;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.app.practical_slips.R;

public class GreetUser extends AppCompatActivity {
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_user_greet);
    }
}

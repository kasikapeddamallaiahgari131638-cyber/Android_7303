package com.sam.radiogroup_radiobutton;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    RadioGroup rb;
    RadioButton rb1,rb2,rb3;
    ImageView img;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rb=findViewById(R.id.rg);
        rb1=findViewById(R.id.rb1);
        rb2=findViewById(R.id.rb2);
        rb3=findViewById(R.id.rb3);

        img=findViewById(R.id.img);
        rb.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                if(rb1.isChecked()){
                    img.setImageResource(R.drawable.india);

                }
                else if(rb2.isChecked()){
                    img.setImageResource(R.drawable.canada);

                }
                else if(rb3.isChecked()){
                    img.setImageResource(R.drawable.japan);

                }
            }
        });




    }
}
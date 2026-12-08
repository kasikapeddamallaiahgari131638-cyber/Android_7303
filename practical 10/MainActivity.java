
package com.example.relativelayoutdemo;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText name, email, password, mobile;
    EditText contactName, contactEmail, subject, message;

    RadioGroup gender;

    Button registerBtn, sendBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Registration Form
        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        mobile = findViewById(R.id.mobile);
        gender = findViewById(R.id.gender);

        registerBtn = findViewById(R.id.registerBtn);

        // Contact Form
        contactName = findViewById(R.id.contactName);
        contactEmail = findViewById(R.id.contactEmail);
        subject = findViewById(R.id.subject);
        message = findViewById(R.id.message);

        sendBtn = findViewById(R.id.sendBtn);

        // Registration Button
        registerBtn.setOnClickListener(v -> {

            if (name.getText().toString().trim().isEmpty() ||
                email.getText().toString().trim().isEmpty() ||
                password.getText().toString().isEmpty() ||
                mobile.getText().toString().trim().isEmpty() ||
                gender.getCheckedRadioButtonId() == -1) {

                Toast.makeText(this,
                    "Please fill all registration details",
                    Toast.LENGTH_SHORT).show();

            } else {

                Toast.makeText(this,
                    "Registration Successful!",
                    Toast.LENGTH_LONG).show();
            }
        });

        // Contact Button
        sendBtn.setOnClickListener(v -> {

            if (contactName.getText().toString().trim().isEmpty() ||
                contactEmail.getText().toString().trim().isEmpty() ||
                subject.getText().toString().trim().isEmpty() ||
                message.getText().toString().trim().isEmpty()) {

                Toast.makeText(this,
                    "Please fill all contact details",
                    Toast.LENGTH_SHORT).show();

            } else {

                Toast.makeText(this,
                    "Message Sent Successfully!",
                    Toast.LENGTH_LONG).show();
            }
        });
    }
}

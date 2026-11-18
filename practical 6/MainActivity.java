
package com.example.telephonyapi;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class MainActivity extends AppCompatActivity {

    TextView txt;
    EditText edt;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txt = findViewById(R.id.txt);
        edt = findViewById(R.id.edt);
        btn = findViewById(R.id.btn);

        TelephonyManager telephonyManager =
                (TelephonyManager) getSystemService(
                        Context.TELEPHONY_SERVICE);

        if (ActivityCompat.checkSelfPermission(
                this, Manifest.permission.READ_PHONE_STATE)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.READ_PHONE_STATE},
                    1);
            return;
        }

        String deviceSoftwareVersion =
                telephonyManager.getDeviceSoftwareVersion();

        String networkOperator =
                telephonyManager.getNetworkOperator();

        String carrier =
                telephonyManager.getNetworkOperatorName();

        String net = null;

        int netType = telephonyManager.getNetworkType();

        switch (netType) {

            case TelephonyManager.NETWORK_TYPE_GSM:
                net = "2g";
                break;

            case TelephonyManager.NETWORK_TYPE_HSDPA:
            case TelephonyManager.NETWORK_TYPE_HSPA:
            case TelephonyManager.NETWORK_TYPE_HSPAP:
            case TelephonyManager.NETWORK_TYPE_HSUPA:
                net = "3g";
                break;

            case TelephonyManager.NETWORK_TYPE_LTE:
                net = "4g";
                break;

            case TelephonyManager.NETWORK_TYPE_NR:
                net = "5g";
                break;

            default:
                net = "Unknown";
                break;
        }

        txt.setText(deviceSoftwareVersion + ":" +
                networkOperator + ":" +
                carrier + ":" + net);

        btn.setOnClickListener(v -> {

            // This is Implicit Intent

            Intent intent = new Intent(Intent.ACTION_CALL);

            intent.setData(Uri.parse(
                    "tel:+91" + edt.getText().toString()));

            if (ActivityCompat.checkSelfPermission(
                    MainActivity.this,
                    Manifest.permission.CALL_PHONE)
                    == PackageManager.PERMISSION_GRANTED) {

                startActivity(intent);

            } else {

                ActivityCompat.requestPermissions(
                        MainActivity.this,
                        new String[]{Manifest.permission.CALL_PHONE},
                        2);
            }
        });
    }
}

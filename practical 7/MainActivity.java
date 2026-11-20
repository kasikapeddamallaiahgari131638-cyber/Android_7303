
package com.example.contentproviderexample;

import android.Manifest;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.content.ContentResolver;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class MainActivity extends AppCompatActivity {

    TextView txt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txt = findViewById(R.id.txt);

        if (ActivityCompat.checkSelfPermission(
                this, Manifest.permission.READ_CONTACTS)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.READ_CONTACTS},
                    1);
            return;
        }

        // URI is for connecting Contact Database
        Uri uri = ContactsContract.CommonDataKinds.Phone.CONTENT_URI;

        // Projection is used for fetching columns
        String[] projection = new String[] {
                ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME_PRIMARY,
                ContactsContract.CommonDataKinds.Phone.NUMBER
        };

        // Selection is for selecting which data from fields
        String selection =
                ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME_PRIMARY
                        + "='Hardik'";

        // Resolver is used to fetch data from ContentProvider
        ContentResolver resolver = getContentResolver();

        // Resolver query uses 5 parameters to make operation on data
        Cursor res = resolver.query(
                uri, projection, selection, null, null);

        if (res == null || res.getCount() == 0) {

            Toast.makeText(
                    this, "Records not found.",
                    Toast.LENGTH_SHORT).show();

        } else {

            if (res.moveToFirst()) {
                txt.setText(
                        "Name: " + res.getString(0)
                        + "\nPhone: " + res.getString(1)
                );
            }
        }

        if (res != null) {
            res.close();
        }
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            String[] permissions,
            int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode, permissions, grantResults);

        if (requestCode == 1 &&
                grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {

            recreate();
        }
    }
}

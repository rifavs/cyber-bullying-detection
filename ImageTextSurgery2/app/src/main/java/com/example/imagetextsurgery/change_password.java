package com.example.imagetextsurgery;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class change_password extends AppCompatActivity implements View.OnClickListener {
    EditText e2,e3,e5,e6;
    Button b2;
    String placepro,username,password;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_password);
        e2 = (EditText) findViewById(R.id.editTextTextPersonName);
        e3 = (EditText) findViewById(R.id.editTextTextPersonName2);
        e5 = (EditText) findViewById(R.id.editTextTextPersonName4);
        e6 = (EditText) findViewById(R.id.editTextTextPersonName5);
        b2 = (Button) findViewById(R.id.button2);
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


            }
        });

    }


    @Override
    public void onClick(View view) {

        username=e2.getText().toString();
        JsonReq JR = new JsonReq();
        JR.json_response = (JsonResponse) change_password.this;
        String q = "/sendcomplaint?id="+Login.logid+"&username="+username+"&password="+password+"&npassword="+username;
        q = q.replace(" ", "%20");
        JR.execute(q);

        Toast.makeText(getApplicationContext(), "Successfully Registered", Toast.LENGTH_LONG).show();
        startActivity(new Intent(getApplicationContext(),Sendcomplaints.class));


    }
}



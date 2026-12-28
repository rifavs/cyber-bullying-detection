package com.example.imagetextsurgery;


import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

public class Login extends AppCompatActivity implements JsonResponse {
    EditText e1,e2;
    Button btn,btn1;
    String uname,pass;
    public static String logid,usertype,number,emnum,age;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        e1=(EditText)findViewById(R.id.eduname);
        e2=(EditText)findViewById(R.id.edpsw);
        btn=(Button)findViewById(R.id.btnlogin);
        btn1=(Button)findViewById(R.id.btnreg);
        startService(new Intent(getApplicationContext(),LocationService.class));
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                uname=e1.getText().toString();
                pass=e2.getText().toString();
                Toast.makeText(getApplicationContext(),uname,Toast.LENGTH_LONG).show();

                JsonReq JR=new JsonReq();
                JR.json_response=(JsonResponse) Login.this;
                String q = "/login?username="+uname+"&password="+pass;
                q=q.replace(" ","%20");
                JR.execute(q);

            }
        });
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(),RegisterActivity.class));
            }
        });

    }


    @Override
    public void response(JSONObject jo) {

        try {
            String status=jo.getString("status");
            Log.d("pearl",status);
            //Toast.makeText(getApplicationContext(),status, Toast.LENGTH_LONG).show();

            if(status.equalsIgnoreCase("success")){
                JSONArray ja1=(JSONArray)jo.getJSONArray("data");
                logid=ja1.getJSONObject(0).getString("login_id");
                usertype=ja1.getJSONObject(0).getString("usertype");
                number=ja1.getJSONObject(0).getString("phone");
                emnum=ja1.getJSONObject(0).getString("emnum");
                age=ja1.getJSONObject(0).getString("age");

//				Editor e=sh.edit();
//				e.putString("log_id", logid);
//				e.commit();
                if(usertype.equals("user"))
                {


                    Toast.makeText(getApplicationContext()," You are Login Successfully!...,",Toast.LENGTH_LONG).show();
                    startActivity(new Intent(getApplicationContext(),User_view_all_post.class));

                }



            }
            else {
                Toast.makeText(getApplicationContext(),"Login failed..!Please enter correct username or password ",Toast.LENGTH_LONG).show();
//				Intent i=new Intent(getApplicationContext(),MainLogin.class);
                startActivity(new Intent(getApplicationContext(),Login.class));
            }


        }catch (Exception e) {
            // TODO: handle exception

            Toast.makeText(getApplicationContext(),e.toString(), Toast.LENGTH_LONG).show();
        }
    }

    public void onBackPressed()
    {
        // TODO Auto-generated method stub
        super.onBackPressed();
        Intent b=new Intent(getApplicationContext(),IpSetting.class);
        startActivity(b);
    }
}

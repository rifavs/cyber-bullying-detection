package com.example.imagetextsurgery;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

public class Viewprofile extends AppCompatActivity implements JsonResponse, AdapterView.OnItemClickListener {

    TextView t1,t2;
    ListView l1;
    String [] fname,lname,place,phone,email,post,value,userid,username,date,post_id,image,details;
    public static String pid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_viewprofile);

        getSupportActionBar().hide();

        t1=(TextView) findViewById(R.id.detail);
        t2=(TextView) findViewById(R.id.username);
        l1=(ListView) findViewById(R.id.lv1);

        l1.setOnItemClickListener(this);

        JsonReq JR = new JsonReq();
        JR.json_response = (JsonResponse) Viewprofile.this;
        String q = "/profile?lid="+Login.logid;
        q = q.replace(" ", "%20");
        JR.execute(q);
        JsonReq JR1 = new JsonReq();
        JR1.json_response = (JsonResponse) Viewprofile.this;
        String q1 = "/profilepost?lid="+Login.logid;
        q1 = q1.replace(" ", "%20");
        JR1.execute(q1);
    }

    @Override
    public void response(JSONObject jo) {
        try {

            String method = jo.getString("method");
            if (method.equalsIgnoreCase("profile")) {
                String status = jo.getString("status");
                Log.d("pearl", status);


                if (status.equalsIgnoreCase("success")) {
                    JSONArray ja1 = (JSONArray) jo.getJSONArray("data");
                    fname = new String[ja1.length()];
                    lname = new String[ja1.length()];
                    place = new String[ja1.length()];
                    phone = new String[ja1.length()];
                    email = new String[ja1.length()];

                    username = new String[ja1.length()];


                    value = new String[ja1.length()];

                    for (int i = 0; i < ja1.length(); i++) {
                        fname[i] = ja1.getJSONObject(i).getString("fname");
                        lname[i] = ja1.getJSONObject(i).getString("lname");
                        place[i] = ja1.getJSONObject(i).getString("place");
                        phone[i] = ja1.getJSONObject(i).getString("phone");
                        username[i] = ja1.getJSONObject(i).getString("fname")+ja1.getJSONObject(i).getString("lname");

                        email[i] = ja1.getJSONObject(i).getString("email");


                        value[i] = "First Name: " + fname[i] + "\nLast Name: " + lname[i] +"\n";
                        t2.setText("@"+fname[i]+lname[i]);
                        t1.setText(fname[i]+" "+lname[i]+"\n"+place[i]+"\n"+phone[i]+"\n"+email[i]);

                    }
//                ArrayAdapter<String> ar = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1, value);
//                l1.setAdapter(ar);
//                    Custimageprofile a = new Custimageprofile(this,image, username,date,post_id);
//                    l1.setAdapter(a);

                }
            } else if (method.equalsIgnoreCase("post")) {


            String status = jo.getString("status");
            Log.d("pearl", status);


            if (status.equalsIgnoreCase("success")) {
                JSONArray ja1 = (JSONArray) jo.getJSONArray("data");
                fname = new String[ja1.length()];
                lname = new String[ja1.length()];
                place = new String[ja1.length()];
                phone = new String[ja1.length()];
                email = new String[ja1.length()];
                image = new String[ja1.length()];
                post_id = new String[ja1.length()];
                date = new String[ja1.length()];

                username = new String[ja1.length()];
                userid = new String[ja1.length()];

                value = new String[ja1.length()];

                for (int i = 0; i < ja1.length(); i++) {
                    fname[i] = ja1.getJSONObject(i).getString("fname");
                    lname[i] = ja1.getJSONObject(i).getString("lname");
                    place[i] = ja1.getJSONObject(i).getString("place");
                    phone[i] = ja1.getJSONObject(i).getString("phone");
                    username[i] = ja1.getJSONObject(i).getString("fname")+ja1.getJSONObject(i).getString("lname");
                    image[i] = ja1.getJSONObject(i).getString("path");
                    post_id[i] = ja1.getJSONObject(i).getString("post_id");
                    date[i] = ja1.getJSONObject(i).getString("date");

                    email[i] = ja1.getJSONObject(i).getString("email");
                    userid[i] = ja1.getJSONObject(i).getString("user_id");

                    value[i] = "First Name: " + fname[i] + "\nLast Name: " + lname[i] +"\n";
                    t2.setText("@"+fname[i]+lname[i]);
                    t1.setText(fname[i]+" "+lname[i]+"\n"+place[i]+"\n"+phone[i]+"\n"+email[i]);

                }
//                ArrayAdapter<String> ar = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1, value);
//                l1.setAdapter(ar);
                Custimageprofile a = new Custimageprofile(this,image, username,date,post_id);
                l1.setAdapter(a);

            }
            }
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
        pid=post_id[i];
        final CharSequence[] items = {"Comment","Cancel"};

        AlertDialog.Builder builder = new AlertDialog.Builder(Viewprofile.this);
        // builder.setTitle("Add Photo!");
        builder.setItems(items, new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int item) {


//                if (items[item].equals("Report"))
//                {
//
//                    JsonReq JR=new JsonReq();
//                    JR.json_response=(JsonResponse) OthersPost.this;
//                    String q = "/report_post?loginid="+Login.logid+"&image_id="+image_id;;
//                    q=q.replace(" ","%20");
//                    JR.execute(q);
//                }

                if (items[item].equals("Comment")) {
                    startActivity(new Intent(getApplicationContext(),Mycomments.class));
                }
                else if (items[item].equals("Cancel")) {
                    dialog.dismiss();
                }
            }

        });
        builder.show();



    }
}
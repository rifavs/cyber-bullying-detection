package com.example.imagetextsurgery;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import com.example.imagetextsurgery.JsonReq;
import com.example.imagetextsurgery.JsonResponse;
import com.example.imagetextsurgery.R;

import org.json.JSONArray;
import org.json.JSONObject;

public class ViewFriendRequest extends AppCompatActivity  implements JsonResponse, AdapterView.OnItemClickListener {
    ListView t1;
    String[] friendsid, userid, friendid, datetime, statuss, val, fname, lname, place;
    String user_ids,frnd_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_friend_request);


        t1 = (ListView) findViewById(R.id.list);
        t1.setOnItemClickListener(this);

        JsonReq JR = new JsonReq();
        JR.json_response = (JsonResponse) ViewFriendRequest.this;
        String q = "/view_request?loginid=" + Login.logid;
        q = q.replace(" ", "%20");
        JR.execute(q);

    }

    @Override
    public void response(JSONObject jo) {

        try {

            String method = jo.getString("method");
            if (method.equalsIgnoreCase("view_request")) {
                String status = jo.getString("status");
                Log.d("pearl", status);
                Toast.makeText(getApplicationContext(), status, Toast.LENGTH_SHORT).show();
                if (status.equalsIgnoreCase("success")) {

                    JSONArray ja1 = (JSONArray) jo.getJSONArray("data");

                    friendsid = new String[ja1.length()];
                    userid = new String[ja1.length()];
                    friendid = new String[ja1.length()];
                    datetime = new String[ja1.length()];
                    statuss = new String[ja1.length()];
                    fname = new String[ja1.length()];
                    lname = new String[ja1.length()];
                    place = new String[ja1.length()];


                    val = new String[ja1.length()];


                    for (int i = 0; i < ja1.length(); i++) {


                        friendsid[i] = ja1.getJSONObject(i).getString("friends_id");
                        userid[i] = ja1.getJSONObject(i).getString("user_id");
                        friendid[i] = ja1.getJSONObject(i).getString("friend_id");
                        datetime[i] = ja1.getJSONObject(i).getString("date_time");
                        statuss[i] = ja1.getJSONObject(i).getString("status");
                        fname[i] = ja1.getJSONObject(i).getString("fname");
                        lname[i] = ja1.getJSONObject(i).getString("lname");
                        place[i] = ja1.getJSONObject(i).getString("place");


//                        Toast.makeText(getApplicationContext(), val[i], Toast.LENGTH_SHORT).show();
                        val[i] = "\nfirst_name:" + fname[i] + "\nlast_name:" + lname[i] + "\nplace:" + place[i];


                    }
                    ArrayAdapter<String> ar = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1, val);
                    t1.setAdapter(ar);


                } else {
                    Toast.makeText(getApplicationContext(), "no data", Toast.LENGTH_LONG).show();

                }
            }

            if (method.equalsIgnoreCase("request_accept")) {
                String status = jo.getString("status");
                Toast.makeText(getApplicationContext(), status, Toast.LENGTH_LONG).show();
                if (status.equalsIgnoreCase("success")) {
                    Toast.makeText(getApplicationContext(), "Accepted!!", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(getApplicationContext(), "Failed!!!", Toast.LENGTH_LONG).show();
                }
            }
            if (method.equalsIgnoreCase("reject_request")) {
                String status = jo.getString("status");
                Toast.makeText(getApplicationContext(), status, Toast.LENGTH_LONG).show();
                if (status.equalsIgnoreCase("success")) {
                    Toast.makeText(getApplicationContext(), "Rejected!!", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(getApplicationContext(), "Failed!!!", Toast.LENGTH_LONG).show();
                }
            }


        } catch (Exception e) {
            // TODO: handle exception

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
        // TODO Auto-generated method stub
//        type_ids=type_id[arg2];
//        lts=lati[arg2];
//        lgs=longi[arg2];
        user_ids=userid[arg2];
        frnd_id=friendsid[arg2];
        final CharSequence[] items = {"Accept","Reject","Cancel"};

        AlertDialog.Builder builder = new AlertDialog.Builder(ViewFriendRequest.this);
        // builder.setTitle("Add Photo!");
        builder.setItems(items, new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int item) {


                if (items[item].equals("Accept"))
                {

                    JsonReq JR=new JsonReq();
                    JR.json_response=(JsonResponse) ViewFriendRequest.this;
                    String q = "/request_accept?frnd_id="+frnd_id;
                    q=q.replace(" ","%20");
                    JR.execute(q);
                }

                if (items[item].equals("Reject")) {
                    JsonReq JR = new JsonReq();
                    JR.json_response = (JsonResponse) ViewFriendRequest.this;
                    String q = "/reject_request?frnd_id=" + frnd_id;
                    q = q.replace(" ", "%20");
                    JR.execute(q);
                }
                else if (items[item].equals("Cancel")) {
                    dialog.dismiss();
                }
            }

        });
        builder.show();
//	Intent i = new Intent(Intent.ACTION_PICK, android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        //startActivityForResult(i, GALLERY_CODE);
    }
    public void onBackPressed()
    {
        // TODO Auto-generated method stub
        super.onBackPressed();
        Intent b=new Intent(getApplicationContext(),Userhome.class);
        startActivity(b);
    }




}



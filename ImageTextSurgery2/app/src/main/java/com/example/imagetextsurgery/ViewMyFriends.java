package com.example.imagetextsurgery;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import android.widget.ListView;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class  ViewMyFriends extends AppCompatActivity implements JsonResponse, AdapterView.OnItemClickListener {
    ListView lv;
    String[] val, fname, lname, place, userid, friendsid,friendid,log_id;

    SharedPreferences sh;
     public static  String user_ids, frnd_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_my_friends);
        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        lv = (ListView) findViewById(R.id.list);
        lv.setOnItemClickListener(this);
        JsonReq JR = new JsonReq();
        JR.json_response = (JsonResponse) ViewMyFriends.this;
        String q = "/view_friends?loginid=" + Login.logid;
        q = q.replace(" ", "%20");
        JR.execute(q);
    }

    @Override
    public void response(JSONObject jo) {

        try {

            String method = jo.getString("method");
            if (method.equalsIgnoreCase("view_friends")) {
                String status = jo.getString("status");
                Log.d("pearl", status);
                Toast.makeText(getApplicationContext(), status, Toast.LENGTH_SHORT).show();
                if (status.equalsIgnoreCase("success")) {

                    JSONArray ja1 = (JSONArray) jo.getJSONArray("data");

                    fname = new String[ja1.length()];
                    place = new String[ja1.length()];
                    lname = new String[ja1.length()];
                    friendsid = new String[ja1.length()];
                    log_id = new String[ja1.length()];
                    userid = new String[ja1.length()];
                    friendid = new String[ja1.length()];
                    val = new String[ja1.length()];


                    for (int i = 0; i < ja1.length(); i++) {


                        fname[i] = ja1.getJSONObject(i).getString("fname");
                        place[i] = ja1.getJSONObject(i).getString("place");
                        lname[i] = ja1.getJSONObject(i).getString("lname");
//                        friendsid[i] = ja1.getJSONObject(i).getString("friends_id");
//                        friendid[i] = ja1.getJSONObject(i).getString("friend_id");
                        userid[i] = ja1.getJSONObject(i).getString("user_id");
                        log_id[i] = ja1.getJSONObject(i).getString("login_id");

//                        Toast.makeText(getApplicationContext(), val[i], Toast.LENGTH_SHORT).show();
                        val[i] = "First_Name : " + fname[i] + "\nLast_Name:  " + lname[i] + "\nPlace:  " + place[i];


                    }
                    ArrayAdapter<String> ar = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1, val);
                    lv.setAdapter(ar);



                } else {
                    Toast.makeText(getApplicationContext(), "no data", Toast.LENGTH_LONG).show();

                }
            }

//                     if(method.equalsIgnoreCase("user_send_request"))
//                   {
//                     String status=jo.getString("status");
//                   Toast.makeText(getApplicationContext(),status, Toast.LENGTH_LONG).show();
//                 if(status.equalsIgnoreCase("success"))
//               {
//                          Toast.makeText(getApplicationContext(),"Your request submitted!", Toast.LENGTH_LONG).show();
//                    }
//                  else if(status.equalsIgnoreCase("duplicate")){
//
//
//                    startActivity(new Intent(getApplicationContext(),Search_User.class));
//                  Toast.makeText(getApplicationContext(), " already friend ", Toast.LENGTH_LONG).show();
//
//             }
//              else{
//                  Toast.makeText(getApplicationContext(),"Your request is not submitted", Toast.LENGTH_LONG).show();
//               }
//               }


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
        SharedPreferences.Editor e=sh.edit();
        e.putString("receiver_id",log_id[arg2]);
        e.putString("name",fname[arg2]);
        e.commit();
        final CharSequence[] items = {"ViewOthersPost","Chat","Cancel"};

        AlertDialog.Builder builder = new AlertDialog.Builder(ViewMyFriends.this);
        // builder.setTitle("Add Photo!");
        builder.setItems(items, new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int item) {




                if (items[item].equals("ViewOthersPost"))
                {

                //    JsonReq JR=new JsonReq();
                  //  JR.json_response=(JsonResponse) ViewMyFriends.this;
                    //String q = "/others_post?frnd_id="+frnd_id;
                    //q=q.replace(" ","%20");
                    //JR.execute(q);
                    startActivity(new Intent(getApplicationContext(),OthersPost.class));
                }else if (items[item].equals("Chat"))
                {

                //    JsonReq JR=new JsonReq();
                  //  JR.json_response=(JsonResponse) ViewMyFriends.this;
                    //String q = "/others_post?frnd_id="+frnd_id;
                    //q=q.replace(" ","%20");
                    //JR.execute(q);
                    startActivity(new Intent(getApplicationContext(),ChatHere.class));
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
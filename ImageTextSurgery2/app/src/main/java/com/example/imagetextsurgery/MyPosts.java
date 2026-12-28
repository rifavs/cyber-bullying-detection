package com.example.imagetextsurgery;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class MyPosts extends AppCompatActivity  implements JsonResponse, AdapterView.OnItemClickListener {
    ListView lv;
    String[]  path,caption,title,val,imageid,uname;
    public static String paths,image_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_posts);
        lv = (ListView) findViewById(R.id.list);
        lv.setOnItemClickListener(this);
        JsonReq JR = new JsonReq();
        JR.json_response = (JsonResponse) MyPosts.this;
        String q = "/my_post?loginid=" + Login.logid;
        q = q.replace(" ", "%20");
        JR.execute(q);
    }

    @Override
    public void response(JSONObject jo) {
        try {

            String method=jo.getString("method");
            if(method.equalsIgnoreCase("my_post")){
                String status=jo.getString("status");
                Log.d("pearl",status);
                Toast.makeText(getApplicationContext(),status, Toast.LENGTH_SHORT).show();
                if(status.equalsIgnoreCase("success")){

                    JSONArray ja1=(JSONArray)jo.getJSONArray("data");

                    imageid=new String[ja1.length()];
                    path=new String[ja1.length()];
                    uname=new String[ja1.length()];
//                    caption=new String[ja1.length()];
                    title=new String[ja1.length()];




                    val=new String[ja1.length()];



                    for(int i = 0;i<ja1.length();i++)
                    {



                        imageid[i]=ja1.getJSONObject(i).getString("post_id");
                        path[i]=ja1.getJSONObject(i).getString("path");
                        uname[i]=ja1.getJSONObject(i).getString("uname");
                        title[i]=ja1.getJSONObject(i).getString("post");
//                        caption[i]=ja1.getJSONObject(i).getString("caption");



//                        Toast.makeText(getApplicationContext(),val[i], Toast.LENGTH_SHORT).show();
                        val[i]="Image path : "+path[i]+"\nTitle:  "+title[i];


                    }
                 //   ArrayAdapter<String> ar=new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1,val);
                    Custimage cc=new Custimage(this,path,title,imageid,uname);
                    lv.setAdapter(cc);



                }

                else {
                    Toast.makeText(getApplicationContext(), "no data", Toast.LENGTH_LONG).show();

                }
            }

            //         if(method.equalsIgnoreCase("user_send_request"))
            //       {
            //         String status=jo.getString("status");
            //       Toast.makeText(getApplicationContext(),status, Toast.LENGTH_LONG).show();
            //     if(status.equalsIgnoreCase("success"))
            //   {
            //              Toast.makeText(getApplicationContext(),"Your request submitted!", Toast.LENGTH_LONG).show();
            //        }
            //      else if(status.equalsIgnoreCase("duplicate")){


            //        startActivity(new Intent(getApplicationContext(),Search_User.class));
            //      Toast.makeText(getApplicationContext(), " already friend ", Toast.LENGTH_LONG).show();

            // }
            //  else{
            //      Toast.makeText(getApplicationContext(),"Your request is not submitted", Toast.LENGTH_LONG).show();
            //   }
            //   }


        }catch (Exception e)
        {
            // TODO: handle exception

            Toast.makeText(getApplicationContext(),e.toString(), Toast.LENGTH_LONG).show();
        }


    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

        paths=path[position];
        image_id=imageid[position];
        final CharSequence[] items = {"Comment","Cancel"};

        AlertDialog.Builder builder = new AlertDialog.Builder(MyPosts.this);
        // builder.setTitle("Add Photo!");
        builder.setItems(items, new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int item) {




                if (items[item].equals("Comment")) {
                    startActivity(new Intent(getApplicationContext(),ViewCommentss.class));
                }
                else if (items[item].equals("Cancel")) {
                    dialog.dismiss();
                }
            }

        });
        builder.show();

    }

        }

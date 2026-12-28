package com.example.imagetextsurgery;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class User_view_all_post extends AppCompatActivity implements JsonResponse, AdapterView.OnItemClickListener {
    public static String image_id;
    ListView lv;
    String user_ids,frnd_id;
    String[]  path,caption,title,val,imageid,friendsid,uname, userid;
    ImageButton img1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_view_all_post);
        lv = (ListView) findViewById(R.id.list);
        img1 = (ImageButton) findViewById(R.id.imghome);
        lv.setOnItemClickListener(this);
        JsonReq JR = new JsonReq();
        JR.json_response = (JsonResponse) User_view_all_post.this;
        String q = "/User_view_all_post?lid="+Login.logid;
        q = q.replace(" ", "%20");
        JR.execute(q);

        img1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),Userhome.class));
            }
        });
    }

    @Override
    public void response(JSONObject jo) {
        try {

            String method=jo.getString("method");
            if(method.equalsIgnoreCase("User_view_all_post")){
                String status=jo.getString("status");
                Log.d("pearl",status);
                Toast.makeText(getApplicationContext(),status, Toast.LENGTH_SHORT).show();
                if(status.equalsIgnoreCase("success")){

                    JSONArray ja1=(JSONArray)jo.getJSONArray("data");

                    imageid=new String[ja1.length()];
                    path=new String[ja1.length()];
                    uname=new String[ja1.length()];
                    title=new String[ja1.length()];




                    val=new String[ja1.length()];



                    for(int i = 0;i<ja1.length();i++)
                    {



                        imageid[i]=ja1.getJSONObject(i).getString("post_id");
                        path[i]=ja1.getJSONObject(i).getString("path");
                        title[i]=ja1.getJSONObject(i).getString("post");
                        uname[i]=ja1.getJSONObject(i).getString("uname");
//                        caption[i]=ja1.getJSONObject(i).getString("friend_id");


//                        Toast.makeText(getApplicationContext(),val[i], Toast.LENGTH_SHORT).show();
                        val[i]="Image path : "+path[i]+"\nTitle:  "+title[i];
//                        Toast.makeText(getApplicationContext(),"qqqqqqqqqqqqqqqqqqqqqqq"+ image_id, Toast.LENGTH_LONG).show();


                    }
                    //   ArrayAdapter<String> ar=new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1,val);
                    //  lv.setAdapter(ar);
                    Custimage cc=new Custimage(this,path,title,imageid,uname);
                    lv.setAdapter(cc);



                }

                else {
                    Toast.makeText(getApplicationContext(), "no data", Toast.LENGTH_LONG).show();

                }
            }
            if (method.equalsIgnoreCase("report_post")) {
                String status = jo.getString("status");
                Toast.makeText(getApplicationContext(), status, Toast.LENGTH_LONG).show();
                if (status.equalsIgnoreCase("success")) {
                    Toast.makeText(getApplicationContext(), "Reported!!", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(getApplicationContext(), "Failed!!!", Toast.LENGTH_LONG).show();
                }
            }
            if (method.equalsIgnoreCase("Comment")) {
                String status = jo.getString("status");
                Toast.makeText(getApplicationContext(), status, Toast.LENGTH_LONG).show();
                if (status.equalsIgnoreCase(" successfully commented")) {
                    Toast.makeText(getApplicationContext(), "Rejected!!", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(getApplicationContext(), "Failed!!!", Toast.LENGTH_LONG).show();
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
    public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
        // TODO Auto-generated method stub
//        type_ids=type_id[arg2];
//        lts=lati[arg2];
//        lgs=longi[arg2];
        //user_ids=userid[arg2];
        //frnd_id=friendsid[arg2];
        image_id=imageid[arg2];
        //final CharSequence[] items = {"Report","Comment","Cancel"};
        final CharSequence[] items = {"Comment","Cancel"};

        AlertDialog.Builder builder = new AlertDialog.Builder(User_view_all_post.this);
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
                    startActivity(new Intent(getApplicationContext(),Comment.class));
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
        Intent b=new Intent(getApplicationContext(),User_view_all_post.class);
        startActivity(b);
    }




}

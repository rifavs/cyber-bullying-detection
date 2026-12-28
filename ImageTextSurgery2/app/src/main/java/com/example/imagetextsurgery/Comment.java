package com.example.imagetextsurgery;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Comment extends AppCompatActivity  implements JsonResponse {
    Button b1;
    EditText e1;
    String[]  comment,imageidd,datetime,val,name;
    String image_id,cmnt;
    ListView li;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comment);
        b1 = (Button) findViewById(R.id.btncomment);
        e1 = (EditText) findViewById(R.id.educomment);
//        b1.setVisibility(View.VISIBLE);
//        e1.setVisibility(View.VISIBLE);

        li=(ListView)findViewById(R.id.list);

        JsonReq JR = new JsonReq();
        JR.json_response = (JsonResponse) Comment.this;
        String q = "/Comment?image_id=" + User_view_all_post.image_id+"&loginid="+Login.logid;
        q = q.replace(" ", "%20");
        JR.execute(q);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cmnt = e1.getText().toString();
                Toast.makeText(getApplicationContext(),cmnt,Toast.LENGTH_LONG).show();
                JsonReq JR = new JsonReq();
                JR.json_response = (JsonResponse) Comment.this;
                String q = "/user_comment_post?comment="+cmnt+"&loginid="+Login.logid+"&image_id="+User_view_all_post.image_id;
                q = q.replace(" ", "%20");
                JR.execute(q);

            }
        });
    }
    @Override
    public void response(JSONObject jo) {
        try {

            String method=jo.getString("method");
            Toast.makeText(getApplicationContext(),method, Toast.LENGTH_SHORT).show();
            if(method.equalsIgnoreCase("Comment")){
                String status=jo.getString("status");
                Log.d("pearl",status);
                Toast.makeText(getApplicationContext(),status, Toast.LENGTH_SHORT).show();
                if(status.equalsIgnoreCase("success")){

                    JSONArray ja1=(JSONArray)jo.getJSONArray("data");


                    imageidd=new String[ja1.length()];
                    comment=new String[ja1.length()];
                    datetime=new String[ja1.length()];
                    name=new String[ja1.length()];




                    val=new String[ja1.length()];



                    for(int i = 0;i<ja1.length();i++)
                    {



                        imageidd[i]=ja1.getJSONObject(i).getString("image_id");
                        comment[i]=ja1.getJSONObject(i).getString("comment");
                        datetime[i]=ja1.getJSONObject(i).getString("date_time");
                        name[i]=ja1.getJSONObject(i).getString("fname")+ja1.getJSONObject(i).getString("lname");
                        // caption[i]=ja1.getJSONObject(i).getString("caption");



//                        Toast.makeText(getApplicationContext(),val[i], Toast.LENGTH_SHORT).show();
                        val[i]="@ :"+name[i]+"\ncomment : "+comment[i]+"\ndatetime:  "+datetime[i];


                    }
                       ArrayAdapter<String> ar=new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1,val);
                   // Custimage cc=new Custimage(this,path,caption,title);
                    li.setAdapter(ar);



                }
                if(status.equalsIgnoreCase("Blocked")) {
                    e1.setVisibility(View.GONE);
                    b1.setVisibility(View.GONE);
                }

                else {
                    Toast.makeText(getApplicationContext(), "no data", Toast.LENGTH_LONG).show();

                }
            }
                else if(method.equalsIgnoreCase("user_comment_post"))
            {
                String status=jo.getString("status");
                Toast.makeText(getApplicationContext(),status, Toast.LENGTH_SHORT).show();
                if(status.equalsIgnoreCase("success"))
                {
                    Toast.makeText(getApplicationContext(), "Comment Added", Toast.LENGTH_LONG).show();
                    startActivity(new Intent(getApplicationContext(),Comment.class));

                }
                if(status.equalsIgnoreCase("B")) {
                    if(Integer.parseInt(Login.age)<=18)
                    {
                        SmsManager sms=SmsManager.getDefault();
                        sms.sendTextMessage(Login.emnum, null, "WARNING!!!!!Your child entered a Bullying content in Social Media... ", null,null);
                    }
                    else {
                        if (Integer.parseInt(jo.getString("count")) >= 3)
//
                        {
                            SmsManager sms = SmsManager.getDefault();
                            sms.sendTextMessage(Login.number, null, "WARNING!!!!Avoid Bullying Content in Social Media... ", null, null);

                        }
                    }
                    startActivity(new Intent(getApplicationContext(),Comment.class));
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


//           else if(method.equalsIgnoreCase("usercheckcount")) {
//                String status = jo.getString("status");
//                Log.d("pearl", status);
//                Toast.makeText(getApplicationContext(), status, Toast.LENGTH_SHORT).show();
//                if (status.equalsIgnoreCase("success")) {
//
////                    JSONArray ja1 = (JSONArray) jo.getJSONArray("data");
//                    if(Integer.parseInt(jo.getString("count"))>=3) {
//                        Toast.makeText(getApplicationContext(),jo.getString("count"), Toast.LENGTH_LONG).show();
//                        SmsManager sms = SmsManager.getDefault();
//                        sms.sendTextMessage(Login.number, null, "WARNING!!!!Avoid Bullying Content in Social Media...", null, null);
//                    }
//                        if(Integer.parseInt(jo.getString("cc"))>=5) {
//
//
////                        SmsManager sms = SmsManager.getDefault();
////                        sms.sendTextMessage(Login.number, null, "Your entered a Bully content ", null, null);
//
////                        JsonReq JR = new JsonReq();
////                        JR.json_response = (JsonResponse) Comment.this;
////                        String q = "/blocked?lid="+Login.logid+"&image_id="+OthersPost.image_id;
////                        q = q.replace(" ", "%20");
////                        JR.execute(q);
//                    }
//                }
//            }
        }catch (Exception e)
        {
            // TODO: handle exception

            Toast.makeText(getApplicationContext(),e.toString(), Toast.LENGTH_LONG).show();
        }


    }

    public void onBackPressed()
    {
        // TODO Auto-generated method stub
        super.onBackPressed();
        Intent b=new Intent(getApplicationContext(),User_view_all_post.class);
        startActivity(b);
    }
}



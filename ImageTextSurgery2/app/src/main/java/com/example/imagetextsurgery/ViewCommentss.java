package com.example.imagetextsurgery;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONObject;

public class ViewCommentss extends AppCompatActivity  implements JsonResponse {
    Button b1;
    EditText e1;
    String[]  comment,imageid,datetime,val,users;
    String image_id,cmnt;
    ListView li;
    ImageView i1;
    SharedPreferences sh;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_commentss);

        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        b1 = (Button) findViewById(R.id.btncomment);
        e1 = (EditText) findViewById(R.id.educomment);
        li=(ListView)findViewById(R.id.list);
        i1=(ImageView)findViewById(R.id.imageView);

        JsonReq JR = new JsonReq();
        JR.json_response = (JsonResponse) ViewCommentss.this;
        String q = "/viewCommentss?image_id=" + MyPosts.image_id;
        q = q.replace(" ", "%20");
        JR.execute(q);


        String pth = "http://"+sh.getString("ip", "")+"/"+ MyPosts.paths;
        pth = pth.replace("~", "");
//	       Toast.makeText(context, pth, Toast.LENGTH_LONG).show();

        Log.d("-------------", pth);
        Picasso.with(getApplicationContext())
                .load(pth)
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background).into(i1);



    }
    @Override
    public void response(JSONObject jo) {
        try {

            String method=jo.getString("method");
            if(method.equalsIgnoreCase("viewCommentss")){
                String status=jo.getString("status");
                Log.d("pearl",status);
                Toast.makeText(getApplicationContext(),status, Toast.LENGTH_SHORT).show();
                if(status.equalsIgnoreCase("success")){

                    JSONArray ja1=(JSONArray)jo.getJSONArray("data");


                    imageid=new String[ja1.length()];
                    comment=new String[ja1.length()];
                    datetime=new String[ja1.length()];
                    users=new String[ja1.length()];




                    val=new String[ja1.length()];



                    for(int i = 0;i<ja1.length();i++)
                    {



                        imageid[i]=ja1.getJSONObject(i).getString("image_id");
                        comment[i]=ja1.getJSONObject(i).getString("comment");
                        datetime[i]=ja1.getJSONObject(i).getString("date_time");
                        users[i]=ja1.getJSONObject(i).getString("fname")+" "+ja1.getJSONObject(i).getString("lname");



//                        Toast.makeText(getApplicationContext(),val[i], Toast.LENGTH_SHORT).show();
                        val[i]="User : "+users[i]+"\nComment : "+comment[i]+"\nDate :  "+datetime[i];


                    }
                    ArrayAdapter<String> ar=new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1,val);
                    // Custimage cc=new Custimage(this,path,caption,title);
                    li.setAdapter(ar);



                }

                else {
                    Toast.makeText(getApplicationContext(), "no data", Toast.LENGTH_LONG).show();

                }
            }
            else if(method.equalsIgnoreCase("user_comment_post"))
            {
                String status=jo.getString("status");
                if(status.equalsIgnoreCase("success"))
                {
                    Toast.makeText(getApplicationContext(), "Comment Added", Toast.LENGTH_LONG).show();
                    startActivity(new Intent(getApplicationContext(), Comment.class));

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
}



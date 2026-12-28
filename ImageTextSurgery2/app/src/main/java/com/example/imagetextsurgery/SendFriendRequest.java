package com.example.imagetextsurgery;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class SendFriendRequest extends AppCompatActivity implements JsonResponse {
    EditText edview;
    ListView lv;
    String[] friend_id,user_id,friends_id,statuses,date_time,val,fsname,lsname,place;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_send_friend_request);
        lv=(ListView)findViewById(R.id.list);
        JsonReq JR=new JsonReq();
        JR.json_response=(JsonResponse) SendFriendRequest.this;
        String q = "/sendrequests";
        q=q.replace(" ","%20");
        JR.execute(q);
    }

    @Override
    public void response(JSONObject jo) {
        try {

            String method=jo.getString("method");
            if(method.equalsIgnoreCase("sendrequests")){
                String status=jo.getString("status");
                Log.d("pearl",status);
                Toast.makeText(getApplicationContext(),status, Toast.LENGTH_SHORT).show();
                if(status.equalsIgnoreCase("success")){
                    JSONArray ja1=(JSONArray)jo.getJSONArray("data");

                    user_id=new String[ja1.length()];
                    friend_id=new String[ja1.length()];
                    friends_id=new String[ja1.length()];
                    date_time=new String[ja1.length()];
                    statuses=new String[ja1.length()];
                    fsname=new String[ja1.length()];
                    lsname=new String[ja1.length()];
                    place=new String[ja1.length()];




                    val=new String[ja1.length()];



                    for(int i = 0;i<ja1.length();i++)
                    {


                        user_id[i]=ja1.getJSONObject(i).getString("user_id");
                        friends_id[i]=ja1.getJSONObject(i).getString("friend_id");
                        friends_id[i]=ja1.getJSONObject(i).getString("friends_id");
                        date_time[i]=ja1.getJSONObject(i).getString("date_time");
                        statuses[i]=ja1.getJSONObject(i).getString("status");
                        fsname[i]=ja1.getJSONObject(i).getString("fname");
                        lsname[i]=ja1.getJSONObject(i).getString("lname");

                        place[i]=ja1.getJSONObject(i).getString("place");



//                        Toast.makeText(getApplicationContext(),val[i], Toast.LENGTH_SHORT).show();
                        val[i]="Friend_Id: "+friends_id[i]+"\nFriends_id:  "+friends_id[i]+"\nDate_Time:  "+date_time[i]+"\nFirst_Name:  "+fsname[i]+"\nLast_Name:  "+lsname[i]+"\nPlace:  "+place[i]+"\nStatus:  "+statuses[i];


                    }
                    ArrayAdapter<String> ar=new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1,val);

                    lv.setAdapter(ar);



                }

                else {
                    Toast.makeText(getApplicationContext(), "no data", Toast.LENGTH_LONG).show();

                }
            }

//			if(method.equalsIgnoreCase("buyprod"))
//			{
//				String status=jo.getString("status");
//				Toast.makeText(getApplicationContext(),status, Toast.LENGTH_LONG).show();
//				if(status.equalsIgnoreCase("success"))
//				{
//					Toast.makeText(getApplicationContext(),"Your order is submitted!", Toast.LENGTH_LONG).show();
//				}
//				else{
//					Toast.makeText(getApplicationContext(),"Your order is not submitted", Toast.LENGTH_LONG).show();
//				}
//			}
        }catch (Exception e)
        {
            // TODO: handle exception

            Toast.makeText(getApplicationContext(),e.toString(), Toast.LENGTH_LONG).show();
        }


    }
}
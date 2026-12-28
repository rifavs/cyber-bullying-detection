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
import android.widget.AdapterView.OnItemClickListener;
import android.widget.Toast;

import com.example.imagetextsurgery.JsonReq;
import com.example.imagetextsurgery.JsonResponse;
import com.example.imagetextsurgery.R;
import com.example.imagetextsurgery.Userhome;

import org.json.JSONArray;
import org.json.JSONObject;

public class Search_User extends AppCompatActivity implements JsonResponse, OnItemClickListener {
    EditText edview;
    ListView lv;
    String[] name,place,phone,email,gender,age,user_id,val;
    String user_ids;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search__user);
        edview=(EditText)findViewById(R.id.eduname);
        edview.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                JsonReq JR=new JsonReq();
                JR.json_response=(JsonResponse) Search_User.this;
                String q = "/viewuserss?search="+edview.getText().toString()+"&lid="+Login.logid;
                q=q.replace(" ","%20");
                JR.execute(q);

            }
        });
        lv=(ListView)findViewById(R.id.list);
        lv.setOnItemClickListener(this);



        JsonReq JR=new JsonReq();
        JR.json_response=(JsonResponse) Search_User.this;
        String q = "/viewusers?lid="+Login.logid;
        q=q.replace(" ","%20");
        JR.execute(q);

    }

    @Override
    public void response(JSONObject jo) {

        try {

            String method=jo.getString("method");
            if(method.equalsIgnoreCase("viewusers")){
                String status=jo.getString("status");
                Log.d("pearl",status);
                Toast.makeText(getApplicationContext(),status, Toast.LENGTH_SHORT).show();
                if(status.equalsIgnoreCase("success")){

                    JSONArray ja1=(JSONArray)jo.getJSONArray("data");

                    user_id=new String[ja1.length()];
                    name=new String[ja1.length()];
                    place=new String[ja1.length()];
                    gender=new String[ja1.length()];
                    age=new String[ja1.length()];
                    phone=new String[ja1.length()];
                    email=new String[ja1.length()];



                    val=new String[ja1.length()];



                    for(int i = 0;i<ja1.length();i++)
                    {


                        user_id[i]=ja1.getJSONObject(i).getString("user_id");
                        name[i]=ja1.getJSONObject(i).getString("names");
                        place[i]=ja1.getJSONObject(i).getString("place");
                        phone[i]=ja1.getJSONObject(i).getString("phone");
                        email[i]=ja1.getJSONObject(i).getString("email");



//                        Toast.makeText(getApplicationContext(),val[i], Toast.LENGTH_SHORT).show();
                        val[i]="name : "+name[i]+"\nplace:  "+place[i]+"\nphone:  "+phone[i]+"\nemail:  "+email[i]+"\ngender:  "+gender[i]+"\nage:  "+age[i];


                    }
                    ArrayAdapter<String> ar=new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1,val);

                    lv.setAdapter(ar);



                }

                else {
                    Toast.makeText(getApplicationContext(), "no data", Toast.LENGTH_LONG).show();

                }
            }

            if(method.equalsIgnoreCase("user_send_request"))
            {
                String status=jo.getString("status");
                Toast.makeText(getApplicationContext(),status, Toast.LENGTH_LONG).show();
                if(status.equalsIgnoreCase("success"))
                {
                    Toast.makeText(getApplicationContext(),"Your request submitted!", Toast.LENGTH_LONG).show();
                    startActivity(new Intent(getApplicationContext(),Search_User.class));
                }
                else if(status.equalsIgnoreCase("duplicate")){


                    startActivity(new Intent(getApplicationContext(),Search_User.class));
                    Toast.makeText(getApplicationContext(), " already friend ", Toast.LENGTH_LONG).show();

                }
                else{
                    Toast.makeText(getApplicationContext(),"Your request is not submitted", Toast.LENGTH_LONG).show();
                }
            }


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
        user_ids=user_id[arg2];

        final CharSequence[] items = {"Request","Cancel"};

        AlertDialog.Builder builder = new AlertDialog.Builder(Search_User.this);
        // builder.setTitle("Add Photo!");
        builder.setItems(items, new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int item) {


                if (items[item].equals("Request"))
                {

                    JsonReq JR=new JsonReq();
                    JR.json_response=(JsonResponse) Search_User.this;
                    String q = "/user_send_request?loginid="+Login.logid+"&friend_id="+user_ids;
                    q=q.replace(" ","%20");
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
        Intent b=new Intent(getApplicationContext(), Userhome.class);
        startActivity(b);
    }




}

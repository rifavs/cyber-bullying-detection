package com.example.imagetextsurgery;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity implements JsonResponse{
    EditText e1, e2, e3, e4, e5, e6, e7, e8,e9,e10,e11;
    Button btn;
    ImageButton im1;
    final int CAMERA_PIC_REQUEST = 0, GALLERY_CODE = 201;
    public static String encodedImage = "", path = "";
    private Uri mImageCaptureUri;
    byte[] byteArray = null;

    String fname, lname, email, phone, place,  uname, pass,cpassword,age,emnum;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        e1=(EditText)findViewById(R.id.edtxtfname);
        e2=(EditText)findViewById(R.id.edtxtLname);
        e3=(EditText)findViewById(R.id.edtxtEmail);
        e4=(EditText)findViewById(R.id.edtxtPhone);
        e5=(EditText)findViewById(R.id.edtxtPlace);
        e7=(EditText)findViewById(R.id.edtxtusname);
        e8=(EditText)findViewById(R.id.edtxtPass);
        e9=(EditText)findViewById(R.id.cpassword);
        e10=(EditText)findViewById(R.id.edtxtage);
        e11=(EditText)findViewById(R.id.edtxtemnum);
        btn=(Button)findViewById(R.id.btnReg);
        im1=(ImageButton)findViewById(R.id.imageButton);

        im1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectImageOption();

            }
        });


        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fname = e1.getText().toString();
                lname = e2.getText().toString();
                email = e3.getText().toString();
                phone = e4.getText().toString();
                place = e5.getText().toString();
                uname = e7.getText().toString();
                pass = e8.getText().toString();
                cpassword=e9.getText().toString();
                age=e10.getText().toString();
                emnum=e11.getText().toString();

                if (fname.equals("")) {
                    e1.setError("Enter Firstname");
                    e1.setFocusable(true);
                }
                else if (lname.equals("")) {
                    e2.setError("Enter Lastname");
                    e2.setFocusable(true);
                }

                else if (phone.equals("")) {
                    e4.setError("Enter phone");
                    e4.setFocusable(true);
                }
                else if (place.equals("")) {
                    e5.setError("Enter Place");
                    e5.setFocusable(true);
                }
                else if (age.equals("")) {
                    e10.setError("Enter Age");
                    e10.setFocusable(true);
                }
                else if (emnum.equals("")) {
                    e11.setError("Enter Emergency Number");
                    e11.setFocusable(true);
                }
                else if (email.equals("")) {
                    e3.setError("Enter Email");
                    e3.setFocusable(true);
                }
                else if (uname.equals("")) {
                    e7.setError("Enter Username");
                    e7.setFocusable(true);
                }
                else if (pass.equals("")) {
                    e8.setError("Enter Password");
                    e8.setFocusable(true);
                }
                else if (cpassword.equals("")) {
                    e9.setError("Confirm Password please");
                    e9.setFocusable(true);
                }
                else if (!cpassword.equalsIgnoreCase(pass)) {
                    e9.setError("Entered Password and Confirm Password is not same");
                    e9.setFocusable(true);
                }
              //  Context(), "First Name : " + fname + "Last Name : " + lname + "Email :" + email + "Phone :" + phone + "Age:" + age + "PlaceToast.makeText(getApplication:" + place + "UserName:" + uname + "Password:" + pass + "Gender:" + gender, Toast.LENGTH_LONG).show();
                else {
                    sendAttach();
//                    JsonReq JR = new JsonReq();
//                    JR.json_response = (JsonResponse) RegisterActivity.this;
//                    String q = "/regi?fname=" + fname + "&lname=" + lname + "&phone=" + phone + "&email=" + email  + "&place=" + place + "&username=" + uname + "&password=" + pass+"&age="+age+"&emnum="+emnum;
//                    q = q.replace(" ", "%20");
//                    JR.execute(q);
                }
            }
        });
    }
    public void response(JSONObject jo) {
        // TODO Auto-generated method stub
        try {
            String status=jo.getString("status");
            Log.d("pearl",status);


            if(status.equalsIgnoreCase("success")){
                Toast.makeText(getApplicationContext(), "REGISTRATION SUCCESS", Toast.LENGTH_LONG).show();
                startActivity(new Intent(getApplicationContext(),Login.class));
            }
            else if(status.equalsIgnoreCase("duplicate")){
                startActivity(new Intent(getApplicationContext(),RegisterActivity.class));
                Toast.makeText(getApplicationContext(), "Username already Exist...", Toast.LENGTH_LONG).show();
            }
            else
            {
                startActivity(new Intent(getApplicationContext(),RegisterActivity.class));

                Toast.makeText(getApplicationContext(), " failed.TRY AGAIN!!", Toast.LENGTH_LONG).show();
            }

        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
        }


    }

    public void onBackPressed()
    {
        // TODO Auto-generated method stub
        super.onBackPressed();
        Intent b=new Intent(getApplicationContext(),Login.class);
        startActivity(b);
    }

    private void sendAttach() {
        try {
            SharedPreferences sh = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
//	            String uid = sh.getString("uid", "");



//	        	rid=View_waste_disposal_request.report_id;


            String q = "http://" +IpSetting.ip+"/api/user_upload_regi_file";
//            String q = "http://" +IpSetting.ip+"/api/user_upload_file";
//	            String q = "/user_upload_file/?image="+imagename+"&desc="+des+"&yts="+yt;
//	        	String q = "http://" +IPSetting.ip+"/TeachersHelper/api.php?action=teacher_upload_notes";
//	        	String q= "api.php?action=teacher_upload_notes&sh_id="+Teacher_view_timetable.s_id+"&desc="+des;
//            Toast.makeText(getApplicationContext(), "Byte Array:"+byteArray.length, Toast.LENGTH_LONG).show();
//            String q = "/regi?fname=" + fname + "&lname=" + lname + "&phone=" + phone + "&email=" + email  + "&place=" + place + "&username=" + uname + "&password=" + pass+"&age="+age+"&emnum="+emnum;
//                    q

            Map<String, byte[]> aa = new HashMap<>();

            aa.put("image",byteArray);
            aa.put("fname",fname.getBytes());
            aa.put("lname",lname.getBytes());
            aa.put("phone",phone.getBytes());
            aa.put("email",email.getBytes());
            aa.put("place",place.getBytes());
            aa.put("username",uname.getBytes());
            aa.put("password",pass.getBytes());
            aa.put("age",age.getBytes());
            aa.put("emnum",emnum.getBytes());


            FileUploadAsync fua = new FileUploadAsync(q);
            fua.json_response = (JsonResponse) RegisterActivity.this;
            fua.execute(aa);
        } catch (Exception e) {
            Toast.makeText(getApplicationContext(), "Exception upload : " + e, Toast.LENGTH_SHORT).show();
        }
    }

    private void sendAttach1() {
        try {
            SharedPreferences sh = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
//
//            pb.setVisibility(View.VISIBLE);
//            String q = "http://" +IpSetting.ip+"/api/usercheckimage";
            String q = "http://"+IpSetting.ip+"/api/usercheckimage";
            Toast.makeText(getApplicationContext(), "Byte Array:"+byteArray.length, Toast.LENGTH_LONG).show();


            Map<String, byte[]> aa = new HashMap<>();

            aa.put("image",byteArray);

            FileUploadAsync fua = new FileUploadAsync(q);
            fua.json_response = (JsonResponse) RegisterActivity.this;
            fua.execute(aa);
        } catch (Exception e) {
            Toast.makeText(getApplicationContext(), "Exception upload : " + e, Toast.LENGTH_SHORT).show();
        }
    }

    private void selectImageOption() {

		/*Android 10+ gallery code
        android:requestLegacyExternalStorage="true"*/

        final CharSequence[] items = {"Capture Photo", "Choose from Gallery", "Cancel"};

        AlertDialog.Builder builder = new AlertDialog.Builder(RegisterActivity.this);
        builder.setTitle("Take Photo!");
        builder.setItems(items, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int item) {

                if (items[item].equals("Capture Photo")) {
                    Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                    //intent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri);
                    startActivityForResult(intent, CAMERA_PIC_REQUEST);

                } else if (items[item].equals("Choose from Gallery")) {
                    Intent i = new Intent(Intent.ACTION_PICK, android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    startActivityForResult(i, GALLERY_CODE);

                } else if (items[item].equals("Cancel")) {
                    dialog.dismiss();
                }
            }
        });
        builder.show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == GALLERY_CODE && resultCode == RESULT_OK && null != data) {

            mImageCaptureUri = data.getData();
            System.out.println("Gallery Image URI : " + mImageCaptureUri);
            //   CropingIMG();

            Uri uri = data.getData();
            Log.d("File Uri", "File Uri: " + uri.toString());
            // Get the path
            //String path = null;
            try {
                path = FileUtils.getPath(this, uri);
                Toast.makeText(getApplicationContext(), "path : " + path, Toast.LENGTH_LONG).show();

                File fl = new File(path);
                int ln = (int) fl.length();

                InputStream inputStream = new FileInputStream(fl);
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                byte[] b = new byte[ln];
                int bytesRead = 0;

                while ((bytesRead = inputStream.read(b)) != -1) {
                    bos.write(b, 0, bytesRead);
                }
                inputStream.close();
                byteArray = bos.toByteArray();

                Bitmap bit = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                im1.setImageBitmap(bit);

                String str = Base64.encodeToString(byteArray, Base64.DEFAULT);
                encodedImage = str;
//                sendAttach1();
            } catch (Exception e) {
                Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
            }
        } else if (requestCode == CAMERA_PIC_REQUEST && resultCode == Activity.RESULT_OK) {

            try {
                Bitmap thumbnail = (Bitmap) data.getExtras().get("data");
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                thumbnail.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                im1.setImageBitmap(thumbnail);
                byteArray = baos.toByteArray();

                String str = Base64.encodeToString(byteArray, Base64.DEFAULT);
                encodedImage = str;
//                sendAttach1();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
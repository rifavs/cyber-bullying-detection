package com.example.imagetextsurgery;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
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
//import android.widget.ProgressBar;
import android.widget.Toast;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class UserAddImages extends AppCompatActivity implements  JsonResponse {
    ImageButton imbtn;
    Button btn;
    EditText e2;
    String caption,title;
//    ProgressBar pb;

    final int CAMERA_PIC_REQUEST = 0, GALLERY_CODE = 201;
    public static String encodedImage = "", path = "";
    private Uri mImageCaptureUri;
    byte[] byteArray = null;

    private int year, month, day;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_add_images);
//        pb = (ProgressBar) findViewById(R.id.simpleProgressBar);
//        pb.setVisibility(View.GONE);
        imbtn=(ImageButton)findViewById(R.id.imagebtn);
//        e1=(EditText) findViewById(R.id.etcaption);
        e2=(EditText) findViewById(R.id.ettitle);

        imbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectImageOption();
            }
        });

        btn=(Button)findViewById(R.id.btnim);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

//                caption=e1.getText().toString();
                title=e2.getText().toString();

                sendAttach();


            }
        });

    }

    private void sendAttach() {
        try {
            SharedPreferences sh = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
//	            String uid = sh.getString("uid", "");



//	        	rid=View_waste_disposal_request.report_id;


            String q = "http://" +IpSetting.ip+"/api/user_upload_file";
//            String q = "http://" +IpSetting.ip+"/api/user_upload_file";
//	            String q = "/user_upload_file/?image="+imagename+"&desc="+des+"&yts="+yt;
//	        	String q = "http://" +IPSetting.ip+"/TeachersHelper/api.php?action=teacher_upload_notes";
//	        	String q= "api.php?action=teacher_upload_notes&sh_id="+Teacher_view_timetable.s_id+"&desc="+des;
            Toast.makeText(getApplicationContext(), "Byte Array:"+byteArray.length, Toast.LENGTH_LONG).show();


            Map<String, byte[]> aa = new HashMap<>();

            aa.put("image",byteArray);
	            aa.put("lati",LocationService.lati.getBytes());
            aa.put("logid",Login.logid.getBytes());
            aa.put("longi",LocationService.logi.getBytes());
            aa.put("title",title.getBytes());

            FileUploadAsync fua = new FileUploadAsync(q);
            fua.json_response = (JsonResponse) UserAddImages.this;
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
            fua.json_response = (JsonResponse) UserAddImages.this;
            fua.execute(aa);
        } catch (Exception e) {
            Toast.makeText(getApplicationContext(), "Exception upload : " + e, Toast.LENGTH_SHORT).show();
        }
    }

    private void selectImageOption() {

		/*Android 10+ gallery code
        android:requestLegacyExternalStorage="true"*/

        final CharSequence[] items = {"Capture Photo", "Choose from Gallery", "Cancel"};

        AlertDialog.Builder builder = new AlertDialog.Builder(UserAddImages.this);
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
                imbtn.setImageBitmap(bit);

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
                imbtn.setImageBitmap(thumbnail);
                byteArray = baos.toByteArray();

                String str = Base64.encodeToString(byteArray, Base64.DEFAULT);
                encodedImage = str;
//                sendAttach1();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }







    @Override
    public void response(JSONObject jo) {
            try {
                String method = jo.getString("method");
                Log.d("result", method);

                if (method.equalsIgnoreCase("usercheckimage")) {
                    String status = jo.getString("status");
                    Log.d("result", status);

                    if (status.equalsIgnoreCase("success")) {
                        String caption = jo.getString("data");
//                        pb.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), "Caption is : "+caption, Toast.LENGTH_LONG).show();
//                        e1.setText(caption);
                        startActivity(new Intent(getApplicationContext(), MyPosts.class));

                    } else if (status.equalsIgnoreCase("failed")) {

                        Toast.makeText(getApplicationContext(), "Image Not Found", Toast.LENGTH_LONG).show();
                        startActivity(new Intent(getApplicationContext(), Userhome.class));
                    }
                }
                else if (method.equalsIgnoreCase("user_upload_file")) {
                    String status = jo.getString("status");
                    Log.d("result", status);

                    if (status.equalsIgnoreCase("success")) {
                        Toast.makeText(getApplicationContext(), "Added Successfully Updated", Toast.LENGTH_LONG).show();
//		                JSONArray ja = (JSONArray) jo.getJSONArray("data");
//		                labels = ja.getJSONObject(0).getString("label");
//		                pre = ja.getJSONObject(0).getString("precatuions");


                        //startActivity(new Intent(getApplicationContext(),Viewmodeldetails.class));
                        startActivity(new Intent(getApplicationContext(), UserAddImages.class));

                    } else if (status.equalsIgnoreCase("failed")) {

                        Toast.makeText(getApplicationContext(), "Image Not Found", Toast.LENGTH_LONG).show();
                        startActivity(new Intent(getApplicationContext(), Userhome.class));
                    }
                    else if (status.equalsIgnoreCase("B")) {

                        Toast.makeText(getApplicationContext(), "Enter value is Cyber Bulled", Toast.LENGTH_LONG).show();
                        startActivity(new Intent(getApplicationContext(), UserAddImages.class));
                    }
                }


            }



            catch(Exception e){
                    e.printStackTrace();
                    Toast.makeText(getApplicationContext(), "Response Exc : " + e.toString(), Toast.LENGTH_LONG).show();
                }

    }
}
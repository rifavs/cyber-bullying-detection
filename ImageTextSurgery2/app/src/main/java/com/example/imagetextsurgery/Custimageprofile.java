package com.example.imagetextsurgery;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.squareup.picasso.Picasso;

import org.json.JSONObject;

public class Custimageprofile extends ArrayAdapter<String>   {
//ImageView e1,e2,e3;
ImageButton i1,e4,e1;
public static String liked="0",postid;
	 private Activity context;       //for to get current activity context
	    SharedPreferences sh,sr;
	private String[] image;
	private String[] username;

	private String[] date;
	private String[] post_id;



	 public Custimageprofile(Activity context, String[] image, String[] username, String[] date, String[] post_id) {
	        //constructor of this class to get the values from main_activity_class


	        super(context, R.layout.cust_images, image);
	        this.context = context;
	        this.image = image;
		    this.username = username;
		 	this.date = date;

		 	this.post_id = post_id;
//		 	this.pdate = pdate;

	    }

	    @Override
	    public View getView(int position, View convertView, ViewGroup parent) {
	                 //override getView() method

	        LayoutInflater inflater = context.getLayoutInflater();
	        View listViewItem = inflater.inflate(R.layout.cust_imagesprofile, null, true);
			//cust_list_view is xml file of layout created in step no.2

//			 e1= (ImageButton) listViewItem.findViewById(R.id.iv1);
//			ImageButton e2= (ImageButton) listViewItem.findViewById(R.id.iv2);
//			ImageButton e3= (ImageButton) listViewItem.findViewById(R.id.ib3);
//			 e4= (ImageButton) listViewItem.findViewById(R.id.ivv1);
//			e4.setVisibility(View.GONE);

			sh=PreferenceManager.getDefaultSharedPreferences(context.getApplicationContext());

//			Toast.makeText(context.getApplicationContext(),"liked : "+sh.getString("liked",""), Toast.LENGTH_SHORT).show();


//			JsonReq JR = new JsonReq();
//			JR.json_response = (JsonResponse) Custimageprofile.this;
//			String q = "/like_or_not_post?postid="+post_id[position]+"&lid="+Login.logid;
//			q = q.replace(" ", "%20");
//			JR.execute(q);
//
//			SharedPreferences.Editor e = sh.edit();
//			e.putString("post_id", post_id[position]);
//			e.commit();
//
//			SharedPreferences.Editor es = sh.edit();
//			es.putString("image", image[position]);
//			es.commit();



//			e1.setOnClickListener(new View.OnClickListener() {
//				@Override
//				public void onClick(View view) {
////					Toast.makeText(context.getApplicationContext(),"liked", Toast.LENGTH_SHORT).show();
//					JsonReq JR = new JsonReq();
//					JR.json_response = (JsonResponse) Custimageprofile.this;
//					String q = "/likepost?postid="+post_id[position]+"&lid="+Login.logid;
//					q = q.replace(" ", "%20");
//					JR.execute(q);
//				}
//			});
//
//			e2.setOnClickListener(new View.OnClickListener() {
//				@Override
//				public void onClick(View view) {
////					Toast.makeText(context.getApplicationContext(),"comment", Toast.LENGTH_SHORT).show();
//
//					Intent intent = new Intent(parent.getContext(), comment.class);
//					parent.getContext().startActivity(intent);
//
//				}
//			});
//
//
//			e3.setOnClickListener(new View.OnClickListener() {
//				@Override
//				public void onClick(View view) {
////					Toast.makeText(context.getApplicationContext(),"share", Toast.LENGTH_SHORT).show();
//
//
//
//								Intent sendIntent = new Intent();
//								sendIntent.setAction(Intent.ACTION_SEND);
//								sendIntent.putExtra(Intent.EXTRA_TEXT, "Check This Post By:"+username[position]+"Image:"+image[position]);
//								sendIntent.setType("text/plain");
//
//								Intent shareIntent = Intent.createChooser(sendIntent, null);
//								parent.getContext().startActivity(shareIntent);


					// Get the file path of the image
					// Get the file path of the image
//					String imageUrl = "http://" + sh.getString("ip", "") + "/" + image[position];
//					imageUrl = imageUrl.replace("~", "");
//
//					try {
//						// Create a URL object from the image URL
//						URL url = new URL(imageUrl);
//
//						// Open a connection to the URL
//						HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//						connection.setDoInput(true);
//						connection.connect();
//
//						// Get the input stream from the connection
//						InputStream input = connection.getInputStream();
//
//						// Create a file object in the app's cache directory
//						File cacheDir = context.getCacheDir();
//						File imageFile = new File(cacheDir, "image.jpg");
//
//						// Create a FileOutputStream to write the image data to the file
//						OutputStream output = new FileOutputStream(imageFile);
//
//						// Copy the image data from the input stream to the output stream
//						byte[] buffer = new byte[1024];
//						int bytesRead;
//						while ((bytesRead = input.read(buffer)) != -1) {
//							output.write(buffer, 0, bytesRead);
//						}
//
//						// Close the streams
//						output.close();
//						input.close();
//
//						// Use the image file path to create the Uri for sharing
//						Uri imageUri = FileProvider.getUriForFile(context, authority, imageFile);
//
//						// Add the Uri to the Intent as an extra
//						sendIntent.putExtra(Intent.EXTRA_STREAM, imageUri);
//
//					} catch (IOException e) {
//						e.printStackTrace();
//					}

//				}
//
//				});
//
	        ImageView im = (ImageView) listViewItem.findViewById(R.id.imageView1);
	        TextView t1=(TextView)listViewItem.findViewById(R.id.textView3);

			TextView t2=(TextView)listViewItem.findViewById(R.id.textView5);
			t1.setText("@:"+username[position]+"\ndate:"+date[position]+"\n:");
//			t2.setText("Phone:-"+phone[position]);
	        sh=PreferenceManager.getDefaultSharedPreferences(getContext());

	       String pth = "http://"+sh.getString("ip", "")+"/"+image[position];
	       pth = pth.replace("~", "");
//	       Toast.makeText(context, pth, Toast.LENGTH_LONG).show();

	        Log.d("-------------", pth);
	        Picasso.with(context)
	                .load(pth)
	                .placeholder(R.drawable.ic_launcher_background)
	                .error(R.drawable.ic_launcher_background).into(im);

	        return  listViewItem;
	    }

		private TextView setText(String string) {
			// TODO Auto-generated method stub
			return null;
		}

//	@Override
//	public void response(JSONObject jo) {
//		try {
//			String method = jo.getString("method");
//			if (method.equalsIgnoreCase("likepost")) {
//
//
//
//				String status = jo.getString("status");
//				Log.d("pearl", status);
//
////				Toast.makeText(context.getApplicationContext(),"status : "+status, Toast.LENGTH_SHORT).show();
//
//
//				if (status.equalsIgnoreCase("success")) {
//
////					Toast.makeText(context.getApplicationContext(),"Liked 1  : ", Toast.LENGTH_SHORT).show();
//
//					SharedPreferences.Editor e = sh.edit();
//					e.putString("liked", "1");
//					e.commit();
//
////					Intent intent = new Intent(parent.getContext(), Search_User.class);
////					parent.getContext().startActivity(intent);
//
//
//				} else {
//
//					SharedPreferences.Editor e = sh.edit();
//					e.putString("liked", "0");
//					e.commit();
//
//				}
//			}
//
//			if (method.equalsIgnoreCase("like_or_not_post")) {
//
//
//				String status = jo.getString("status");
//				Log.d("pearl", status);
//
//				if (status.equalsIgnoreCase("success")) {
//
////					Toast.makeText(context.getApplicationContext(),"qqqqqq : "+status, Toast.LENGTH_SHORT).show();
//
//					e1.setVisibility(View.GONE);
//					e4.setVisibility(View.VISIBLE);
//
//					SharedPreferences.Editor e = sh.edit();
//					e.putString("liked", "1");
//					e.commit();
//
//
//				} else {
//
//					SharedPreferences.Editor e = sh.edit();
//					e.putString("liked", "0");
//					e.commit();
//
//				}
//			}
//		}
//		catch(Exception e){
//			// TODO: handle exception
//
//			Toast.makeText(context.getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
		}
//	}
//}
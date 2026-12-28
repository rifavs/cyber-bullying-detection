package com.example.imagetextsurgery;

import com.squareup.picasso.Picasso;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.Image;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.ContextCompat;

import org.json.JSONObject;

public class Custimage extends ArrayAdapter<String> implements JsonResponse  {

	 private Activity context;       //for to get current activity context
	    SharedPreferences sh;
	private String[] image;
	private String[] title;
	private String[] iid;
	private String[] uname;
	
	 public Custimage(Activity context, String[] image,String[] title,String[] iid,String[] uname) {
	        //constructor of this class to get the values from main_activity_class

	        super(context, R.layout.cust_images, image);
	        this.context = context;
	        this.image = image;
		 	this.title = title;
		 	this.iid = iid;
		 	this.uname = uname;
	    }

	    @Override
	    public View getView(int position, View convertView, ViewGroup parent) {
	                 //override getView() method

	        LayoutInflater inflater = context.getLayoutInflater();
	        View listViewItem = inflater.inflate(R.layout.cust_images, null, true);
			//cust_list_view is xml file of layout created in step no.2

	        ImageView im = (ImageView) listViewItem.findViewById(R.id.imageView1);
//	        TextView t1=(TextView)listViewItem.findViewById(R.id.textView3);

			TextView t2=(TextView)listViewItem.findViewById(R.id.textView5);
			t2.setText("@"+uname[position]+"\n"+title[position]);
	        sh=PreferenceManager.getDefaultSharedPreferences(getContext());

			ImageButton b1=(ImageButton) listViewItem.findViewById(R.id.imageButton2) ;
			b1.setFocusable(false);
			b1.setTag(position);
			b1.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					final int position = (Integer)view.getTag();
//					Toast.makeText(getContext(), position+"",Toast.LENGTH_SHORT).show();

					JsonReq JR = new JsonReq();
                    JR.json_response = (JsonResponse) Custimage.this;
                    String q = "/like?logid=" + Login.logid + "&iid=" + iid[position];
                    q = q.replace(" ", "%20");
                    JR.execute(q);
				}
			});

	        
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


	public void response(JSONObject jo) {
		// TODO Auto-generated method stub
		try {
			String status=jo.getString("status");
			Log.d("pearl",status);


			if(status.equalsIgnoreCase("success")){
//				Toast.makeText(context, "Liked Success", Toast.LENGTH_LONG).show();
				context.startActivity(new Intent(context,OthersPost.class));
			}

			else
			{
				Toast.makeText(context, " Failed!!", Toast.LENGTH_LONG).show();
			}

		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			Toast.makeText(context, e.toString(), Toast.LENGTH_LONG).show();
		}


	}
}
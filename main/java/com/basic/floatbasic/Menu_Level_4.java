package com.basic.floatbasic;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;

public class Menu_Level_4 extends Activity {

	private Button Level_4_Stage_1;
	private Button Level_4_Stage_2;
	private Button Level_4_Stage_3;
	private Button Level_4_Stage_4;
	private Button Level_4_Stage_5;
	private Button Level_4_Stage_6;
	private Button Level_4_Stage_7;
	private Button Level_4_Stage_8;
	private Button Level_4_Stage_9;
	
	 @Override
	    protected void onCreate(Bundle savedInstanceState) {
	        super.onCreate(savedInstanceState);
	        setContentView(R.layout.buttons_level_4);
        });
	        
	        Level_4_Stage_1 = (Button)this.findViewById(R.id.Level_4_Stage_1);
	  	    
	  	    Level_4_Stage_1.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
		        Intent gameIntent = new Intent(v.getContext(), Level_4_Stage_1.class);
		        startActivity(gameIntent);
				}
	  	    });	  
	  	    
	  	    Level_4_Stage_2 = (Button)this.findViewById(R.id.Level_4_Stage_2);
		    
		    Level_4_Stage_2.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
		        Intent gameIntent = new Intent(v.getContext(), Level_4_Stage_2.class);
		        startActivity(gameIntent);
				}
		    });
		    
		    Level_4_Stage_3 = (Button)this.findViewById(R.id.Level_4_Stage_3);
	  	    
	  	    Level_4_Stage_3.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
		        Intent gameIntent = new Intent(v.getContext(), Level_4_Stage_3.class);
		        startActivity(gameIntent);
				}
	  	    });
	  	    
	  	    Level_4_Stage_4 = (Button)this.findViewById(R.id.Level_4_Stage_4);
		    
		    Level_4_Stage_4.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
		        Intent gameIntent = new Intent(v.getContext(), Level_4_Stage_4.class);
		        startActivity(gameIntent);
				}
		    });
		    
		    Level_4_Stage_5 = (Button)this.findViewById(R.id.Level_4_Stage_5);
	  	    
	  	    Level_4_Stage_5.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
		        Intent gameIntent = new Intent(v.getContext(), Level_4_Stage_5.class);
		        startActivity(gameIntent);
				}
	  	    });
	  	    
	  	    Level_4_Stage_6 = (Button)this.findViewById(R.id.Level_4_Stage_6);
		    
		    Level_4_Stage_6.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
		        Intent gameIntent = new Intent(v.getContext(), Level_4_Stage_6.class);
		        startActivity(gameIntent);
				}
		    });
		    
		    Level_4_Stage_7 = (Button)this.findViewById(R.id.Level_4_Stage_7);
	  	    
	  	    Level_4_Stage_7.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
		        Intent gameIntent = new Intent(v.getContext(), Level_4_Stage_7.class);
		        startActivity(gameIntent);
				}
	  	    });
	  	    
	  	    Level_4_Stage_8 = (Button)this.findViewById(R.id.Level_4_Stage_8);
		    
		    Level_4_Stage_8.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
		        Intent gameIntent = new Intent(v.getContext(), Level_4_Stage_8.class);
		        startActivity(gameIntent);
				}
		    });
		    
		    Level_4_Stage_9 = (Button)this.findViewById(R.id.Level_4_Stage_9);
	  	    
	  	    Level_4_Stage_9.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
		        Intent gameIntent = new Intent(v.getContext(), Level_4_Stage_9.class);
		        startActivity(gameIntent);
				}
	  	    });
	 }
}

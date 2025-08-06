package com.basic.floatbasic;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;

public class Menu_Main extends Activity {
	
	private Button Menu_Level_2;
	private Button Menu_Level_3;
	private Button Menu_Level_4;
	private Button Menu_Level_5;
	
	@Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.buttons_menu);
        });
  	    
  	    Menu_Level_2 = (Button)this.findViewById(R.id.Menu_Level_2);
	    
	    Menu_Level_2.setOnClickListener(new OnClickListener() {
		@Override
		public void onClick(View v) {
	        Intent gameIntent = new Intent(v.getContext(), Menu_Level_2.class);
	        startActivity(gameIntent);
			}
	    });	  
	    
	    Menu_Level_3 = (Button)this.findViewById(R.id.Menu_Level_3);
  	    
  	    Menu_Level_3.setOnClickListener(new OnClickListener() {
		@Override
		public void onClick(View v) {
	        Intent gameIntent = new Intent(v.getContext(), Menu_Level_3.class);
	        startActivity(gameIntent);
			}
  	    });

		Menu_Level_4 = (Button)this.findViewById(R.id.Menu_Level_4);

		Menu_Level_4.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				Intent gameIntent = new Intent(v.getContext(), Menu_Level_4.class);
				startActivity(gameIntent);
			}
		});

		Menu_Level_5 = (Button)this.findViewById(R.id.Menu_Level_5);

		Menu_Level_5.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				Intent gameIntent = new Intent(v.getContext(), Menu_Level_5.class);
				startActivity(gameIntent);
			}
		});
	}
}

package com.favour.casttwo;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.graphics.Color;

public class MainActivity extends Activity {
  LinearLayout root; TextView status;
  int purple=Color.rgb(185,162,255), bg=Color.rgb(16,15,21), panel=Color.rgb(27,25,34);
  void note(String s){status.setText(s);}
  @Override public void onCreate(Bundle b){super.onCreate(b); getWindow().setStatusBarColor(bg);getWindow().setNavigationBarColor(bg);build();}
  TextView text(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setPadding(0,8,0,8);return t;}
  void build(){
    ScrollView scroll=new ScrollView(this); root=new LinearLayout(this);root.setOrientation(1);root.setPadding(24,24,24,24);root.setBackgroundColor(bg);scroll.addView(root);setContentView(scroll);
    TextView brand=text("CAST TWO  •  WIRELESS CASTING",18,Color.WHITE);root.addView(brand);
    TextView intro=text("Your screen, on the big screen.\nConnect to a compatible TV and share media or use Android's built-in screen casting.",15,Color.LTGRAY);root.addView(intro);
    cardTitle("NEARBY DEVICES");
    Button scan=button("Open TV / screen-cast settings");root.addView(scan);scan.setOnClickListener(v->openCastSettings());
    root.addView(text("Android controls Miracast / wireless display discovery. Select your LG TV in the system panel if your phone and TV support the same casting standard.",12,Color.LTGRAY));
    cardTitle("MEDIA CASTING");
    Button choose=button("Choose video or audio");root.addView(choose);choose.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.setType("*/*");i.putExtra(Intent.EXTRA_MIME_TYPES,new String[]{"video/*","audio/*"});i.addCategory(Intent.CATEGORY_OPENABLE);startActivityForResult(i,10);});
    Button share=button("Share selected media to a TV app");root.addView(share);share.setOnClickListener(v->note("Choose a media file first, then use Android's share menu to select a compatible TV receiver."));
    cardTitle("LIVE SCREEN MIRRORING");
    root.addView(text("Use Android's native wireless display / Cast feature. When the system offers your LG TV, choose it to mirror the phone. Sound is routed by Android and TV support.",14,Color.WHITE));
    Button mirror=button("Start live screen mirroring");root.addView(mirror);mirror.setOnClickListener(v->openCastSettings());
    cardTitle("STATUS");status=text("Ready. Choose a casting option above.",13,purple);root.addView(status);
    root.addView(text("Note: Availability depends on the phone manufacturer, Android version, Wi-Fi Direct / Miracast support, and TV model. This app opens the native Android casting interface; it does not force unsupported devices to mirror.",11,Color.LTGRAY));
  }
  void cardTitle(String s){TextView t=text(s,12,purple);t.setPadding(0,24,0,8);root.addView(t);}
  Button button(String s){Button b=new Button(this);b.setText(s);b.setTextColor(Color.rgb(22,19,29));b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(purple));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=8;root.addView(b,p);return b;}
  void openCastSettings(){
    Intent[] intents={new Intent("android.settings.WIFI_DISPLAY_SETTINGS"),new Intent(Settings.ACTION_CAST_SETTINGS),new Intent(Settings.ACTION_SETTINGS)};
    for(Intent i:intents){try{startActivity(i);note("Opened Android casting settings. Select your TV if it appears.");return;}catch(Exception ignored){}}
    note("Open Settings and search for Cast, Smart View, or Wireless display.");
  }
  @Override protected void onActivityResult(int request,int result,Intent data){super.onActivityResult(request,result,data);if(request==10&&result==RESULT_OK&&data!=null){Uri uri=data.getData();if(uri!=null){Intent send=new Intent(Intent.ACTION_SEND);send.setDataAndType(uri,getContentResolver().getType(uri));send.putExtra(Intent.EXTRA_STREAM,uri);send.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);try{startActivity(Intent.createChooser(send,"Cast media with"));note("Choose a compatible TV receiver.");}catch(Exception e){note("No compatible media-sharing app was found.");}}}}
}
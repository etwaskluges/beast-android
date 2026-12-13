package com.fcrasher.beast;


import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.ActionBar;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.CountDownTimer;
import android.support.v7.app.ActionBarActivity;
import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import org.w3c.dom.Text;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Profil1 extends ActionBarActivity{
    //rwdf
    private Profil1 context;
    private ReadWriteDeleteFiles rwfd = null;

    private Button go;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        String extracted_hex = getSharedPreferences("COLOR_STYLE", 0).getString("BG_COLOR", "#EEEEEE");
        findViewById(R.id.profil).getRootView().setBackgroundColor(Color.parseColor(extracted_hex));


        go = (Button) findViewById(R.id.go);


        //rwdf
        context = Profil1.this;
        rwfd = new ReadWriteDeleteFiles(context);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_back_home, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_home) {
            Intent intent = new Intent(getApplicationContext(), MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            return true;
        }
        if (item.getItemId() == R.id.action_example) {
            finish();

            return true;
        }
        return super.onOptionsItemSelected(item);
    }




    public void click_go(View view) {
        starter();
    }

    void starter() {
        rwfd.addfile("Lvl;1;"+"tracer","archive");
        Random r = new Random();
        int i1 = r.nextInt(8 - 1) + 1;
        Intent intent=new Intent(Profil1.this, check.class);
        intent.putExtra("rand", i1);
        startActivity(intent);
        finish();


    }

}

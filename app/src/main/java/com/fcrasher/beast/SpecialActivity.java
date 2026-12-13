package com.fcrasher.beast;

import android.content.Intent;
import android.graphics.Color;
import android.support.v7.app.ActionBarActivity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;



public class SpecialActivity extends ActionBarActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_special);
        int levler = getIntent().getIntExtra("lvl", 0);
        getSupportActionBar().setTitle("Special //  Dein LvL: " + levler);

        String extracted_hex = getSharedPreferences("COLOR_STYLE", 0).getString("BG_COLOR", "#EEEEEE");
        findViewById(R.id.special).getRootView().setBackgroundColor(Color.parseColor(extracted_hex));

        findViewById(R.id.btn_wildcard).setEnabled(false);
        Button rights = (Button) findViewById(R.id.spec_rechte);
        rights.setEnabled(false);
        rights.setText(R.string.demo_server_unavailable);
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
}

package com.fcrasher.beast;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.support.v7.app.ActionBarActivity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;





public class Hypnose extends ActionBarActivity {
    private static final int DEMO_LEVEL = 4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_hypnose);

        String extracted_hex = getSharedPreferences("COLOR_STYLE", 0).getString("BG_COLOR", "#EEEEEE");
        findViewById(R.id.container).getRootView().setBackgroundColor(Color.parseColor(extracted_hex));

        String[] favoriteTVShows = {"Module" , "Profil 1" , "Profil 2", "Profil 3" ,"Special","Parser"};

        // The ListAdapter acts as a bridge between the data and each ListItem
        // You fill the ListView with a ListAdapter. You pass it a context represented by
        // this. A Context provides access to resources you need.
        // android.R.layout.simple_list_item_1 is one of the resources needed.
        // It is a predefined layout provided by Android that stands in as a default

        ListAdapter theAdapter = new ArrayAdapter<String>(this,R.layout.mylist,
                favoriteTVShows){
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {

                View view = super.getView(position, convertView, parent);
                TextView text = (TextView) view.findViewById(android.R.id.text1);
                if(position>(DEMO_LEVEL-1)) {
                    text.setTextColor(Color.GRAY);
                }
                if(position==5 && DEMO_LEVEL>=1){
                    text.setTextColor(Color.BLACK);
                }
                if(position==4 && DEMO_LEVEL>=1){
                    text.setTextColor(Color.BLACK);
                }

                return view;
            }
        };

        // ListViews display data in a scrollable list
        ListView theListView = (ListView) findViewById(R.id.button_lvl);

        // Tells the ListView what data to use
        theListView.setAdapter(theAdapter);
        theListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position,
                                    long id) {

                String item = ((TextView) view).getText().toString();
                if("Module".equals(item)) {
                    clicklvl1();
                }
                if("Profil 1".equals(item)) {
                    clicklvl2();
                }
                if("Profil 2".equals(item)) {
                    clicklvl3();
                }
                if("Profil 3".equals(item)) {
                    clicklvl4();
                }
                if("Special".equals(item)) {
                    click_special();
                }
                if("Parser".equals(item)) {
                    click_parser();
                }




            }
        });


        getSupportActionBar().setTitle(R.string.demo_module_title);
    }

    void clicklvl1() {
        if(DEMO_LEVEL>=1) {
            startActivity(new Intent(this, Lvl1Activity.class));
        }


    }
    void clicklvl2() {
        if(DEMO_LEVEL>=2) {
            startActivity(new Intent(this, Profil1.class));
        }
    }
    void clicklvl3() {
        if(DEMO_LEVEL>=3) {
            startActivity(new Intent(this, Lvl3Activity.class));
        }
    }
    void clicklvl4() {
        if(DEMO_LEVEL>=4) {
            startActivity(new Intent(this, Lvl4Activity.class));
        }
    }
    void click_special() {
        Intent intent = new Intent(this, SpecialActivity.class);
        intent.putExtra("lvl", DEMO_LEVEL);
        startActivity(intent);
    }

    void click_parser() {
        if(DEMO_LEVEL>=1) {
            startActivity(new Intent(this, Parser_modul.class));
        }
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

}
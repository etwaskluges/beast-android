package com.fcrasher.beast;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.StrictMode;
import android.support.v7.app.ActionBarActivity;
import android.support.v7.app.ActionBar;
import android.support.v4.app.Fragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.os.Build;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;


public class InfoActivity extends ActionBarActivity {

    //URL to get JSON Array
    private static String url = "https://beast.example.invalid/checker.php?Imei=";

    //JSON Node Names
    private static final String TAG_USER = "user";
    private static final String TAG_ID = "id";
    private static final String TAG_NAME = "name";
    private static final String TAG_IMEI = "imei";
    private static final String TAG_LVL = "lvl";
    private static final String TAG_RECHTE = "rechte";

    private boolean connected = false;
    private String imei_id;

    JSONArray user = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_info);

        String extracted_hex = getSharedPreferences("COLOR_STYLE", 0).getString("BG_COLOR", "#EEEEEE");
        findViewById(R.id.container).getRootView().setBackgroundColor(Color.parseColor(extracted_hex));

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);

        imei_id = "000000000000000";

        //wifi
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_MOBILE).getState() == NetworkInfo.State.CONNECTED ||
                connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_WIFI).getState() == NetworkInfo.State.CONNECTED) {
            //we are connected to a network
            connected = true;
        }
        if (connected == true) {

            // Creating new JSON Parser
            JSONParser2 jParser = new JSONParser2();

            // Getting JSON from URL
            JSONObject json = jParser.getJSONFromUrl(url + imei_id);
            if (json != null) {
                try {
                    // Getting JSON Array
                    user = json.getJSONArray(TAG_USER);
                    JSONObject c = user.getJSONObject(0);

                    // Storing  JSON item in a Variable
                    String id = c.getString(TAG_ID);
                    String name = c.getString(TAG_NAME);
                    String imei = c.getString(TAG_IMEI);
                    String lvl = c.getString(TAG_LVL);
                    String rechte = c.getString(TAG_RECHTE);


                    String cutimei = imei.substring(9, 14);

                    // Simple array with a list of my favorite TV shows
                    String[] favoriteTVShows = {"Id: " + id, "Name: " + name, "Imei: **********" + cutimei, "Lvl: " + lvl,"Rechte: "+rechte};

                    // The ListAdapter acts as a bridge between the data and each ListItem
                    // You fill the ListView with a ListAdapter. You pass it a context represented by
                    // this. A Context provides access to resources you need.
                    // android.R.layout.simple_list_item_1 is one of the resources needed.
                    // It is a predefined layout provided by Android that stands in as a default

                    ListAdapter theAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,
                            favoriteTVShows){
                        @Override
                        public View getView(int position, View convertView, ViewGroup parent) {

                            View view = super.getView(position, convertView, parent);
                            TextView text = (TextView) view.findViewById(android.R.id.text1);


                            text.setTextColor(Color.BLACK);


                            return view;
                        }
                        };

                    // ListViews display data in a scrollable list
                    ListView theListView = (ListView) findViewById(R.id.infor);

                    // Tells the ListView what data to use
                    theListView.setAdapter(theAdapter);
                    theListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> parent, View view, int position,
                                                long id) {

                            String item = ((TextView) view).getText().toString();
                            if("Rechte: admin".equals(item)) {
                                adminpanel();
                            }


                        }
                    });




                } catch (JSONException e) {
                    e.printStackTrace();
                }
            } else {
                String[] favoriteTVShows = {"Keine", "Verbindung", "zum", "Server"};


                ListAdapter theAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,
                        favoriteTVShows);

                // ListViews display data in a scrollable list
                ListView theListView = (ListView) findViewById(R.id.infor);

                // Tells the ListView what data to use
                theListView.setAdapter(theAdapter);
            }
        }
        else {
            String[] favoriteTVShows = {"Schalten", "Sie", "Ihr", "Internet","an"};


            ListAdapter theAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,
                    favoriteTVShows);

            // ListViews display data in a scrollable list
            ListView theListView = (ListView) findViewById(R.id.infor);

            // Tells the ListView what data to use
            theListView.setAdapter(theAdapter);
        }

    }


    public void adminpanel(){

        startActivity(new Intent(this, Admin.class));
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

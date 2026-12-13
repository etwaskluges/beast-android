/*
        imei_id = "000000000000000";

public boolean onCreateOptionsMenu(Menu menu) {
        imei = (TextView) findViewById(R.id.imei);
        imei.setText(imei_id);
        info = (TextView) findViewById(R.id.info);
        info.setText(Html.fromHtml(getString(R.string.info)));
       */
package com.fcrasher.beast;

import java.util.ArrayList;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONException;
import org.json.JSONObject;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.v7.app.ActionBarActivity;
import android.text.Html;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class LoginActivity extends ActionBarActivity implements OnClickListener{

    private EditText user, imei;
    private Button  mRegister;
    private String imei_id;
    private TextView info;
    private TextView imei_t;
    private String servuser;

    //rwdf
    private Context context;
    private ReadWriteDeleteFiles rwfd = null;


    // Progress Dialog
    private ProgressDialog pDialog;

    // JSON parser class
    JSONParser jsonParser = new JSONParser();

    //php login script

    //localhost :
    //testing on your device
    //put your local ip instead,  on windows, run CMD > ipconfig
    //or in mac's terminal type ifconfig and look for the ip under en0 or en1
    // private static final String LOGIN_URL = "https://beast.example.invalid/webservice/register.php";

    //testing on Emulator:
    private static final String LOGIN_URL = "https://beast.example.invalid/signup.php";

    //testing from a real server:
    //private static final String LOGIN_URL = "https://beast.example.invalid/webservice/register.php";

    //ids
    private static final String TAG_SUCCESS = "success";
    private static final String TAG_MESSAGE = "message";

    //wifi
    private boolean connected;
    private TextView no_internet;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // TODO Auto-generated method stub
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        imei_id = "000000000000000";

        user = (EditText)findViewById(R.id.user);
        imei = (EditText)findViewById(R.id.imei);

        //wifi
        ConnectivityManager connectivityManager = (ConnectivityManager)getSystemService(Context.CONNECTIVITY_SERVICE);
        if(connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_MOBILE).getState() == NetworkInfo.State.CONNECTED ||
                connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_WIFI).getState() == NetworkInfo.State.CONNECTED) {
            //we are connected to a network
            connected = true;
        }
        no_internet = (TextView)findViewById(R.id.no_internet);

        //rwdf
        context = LoginActivity.this;


        mRegister = (Button)findViewById(R.id.email_sign_in_button);
        mRegister.setOnClickListener(this);

    }
    public boolean onCreateOptionsMenu(Menu menu) {
        imei_t = (TextView) findViewById(R.id.imei);
        imei_t.setText(imei_id);
        info = (TextView) findViewById(R.id.info);
        info.setText(Html.fromHtml(getString(R.string.info)));
        if(connected==false) {
            mRegister.setVisibility(View.INVISIBLE);
            no_internet.setVisibility(View.VISIBLE);
        }
        return true;
    }

    public void AppExit()
    {

        this.finish();
        Intent intent = new Intent(Intent.ACTION_MAIN);
        intent.addCategory(Intent.CATEGORY_HOME);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);

    int pid = android.os.Process.myPid();// use this if you want to kill your activity. But its not a good one to do.
    android.os.Process.killProcess(pid);

    }

    public void onClick(View v) {
        // TODO Auto-generated method stub
        ConnectivityManager connectivityManager = (ConnectivityManager)getSystemService(Context.CONNECTIVITY_SERVICE);
        if(connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_MOBILE).getState() == NetworkInfo.State.CONNECTED ||
                connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_WIFI).getState() == NetworkInfo.State.CONNECTED) {
            //we are connected to a network
            connected = true;
        }
        else{
            connected = false;

        }

        if(connected==true) {
            new CreateUser().execute();
        }
        else{
            finish();
            startActivity(getIntent());
        }

    }
    class CreateUser extends AsyncTask<String, Void, String> {

        /**
         * Before starting background thread Show Progress Dialog
         * */
        boolean failure = false;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            pDialog = new ProgressDialog(LoginActivity.this);
            pDialog.setMessage("Creating User...");
            pDialog.setIndeterminate(false);
            pDialog.setCancelable(true);
            pDialog.show();
        }

        @Override
        protected String doInBackground(String... args) {
            // TODO Auto-generated method stub
            // Check for success tag
            int success;
            String username = user.getText().toString();
            String imei = imei_id;
            try {
                // Building Parameters
                List params = new ArrayList();
                params.add(new BasicNameValuePair("User", username));
                params.add(new BasicNameValuePair("Imei", imei));

                Log.d("request!", "starting");

                //Posting user data to script
                JSONObject json = jsonParser.makeHttpRequest(
                        LOGIN_URL, "POST", params);

                // full json response
                Log.d("Login attempt", json.toString());

                // json success element
                success = json.getInt(TAG_SUCCESS);
                if (success == 1) {
                    Log.d("User Created!", json.toString());
                    //rwfd.deletefile();
                    servuser = json.getString(TAG_MESSAGE);
                    rwfd = new ReadWriteDeleteFiles(context);
                    rwfd.writefile(servuser,"eingabe");
                    //rwfd.writefile(user.getText().toString());

                    finish();
                    AppExit();
                    return json.getString(TAG_MESSAGE);
                }else{
                    Log.d("Login Failure!", json.getString(TAG_MESSAGE));
                    return json.getString(TAG_MESSAGE);

                }
            } catch (JSONException e) {
                e.printStackTrace();
            }

            return null;

        }
        /**
         * After completing background task Dismiss the progress dialog
         * **/
        protected void onPostExecute(String file_url) {
            // dismiss the dialog once product deleted
            pDialog.dismiss();
            if (file_url != null){
                Toast.makeText(LoginActivity.this, file_url, Toast.LENGTH_LONG).show();
            }

        }

    }
}


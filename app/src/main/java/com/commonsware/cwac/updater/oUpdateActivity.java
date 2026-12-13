package com.commonsware.cwac.updater;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.content.Intent;
import android.app.Activity;
import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;

import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.TextView;


import com.fcrasher.beast.Hypnose;
import com.fcrasher.beast.MainActivity;
import com.fcrasher.beast.R;
import com.fcrasher.beast.Versio;


public class oUpdateActivity extends Activity {

    private TextView versionCodeLabel;

    private static String TAG = oUpdateActivity.class.getName();
    private static long SLEEP_TIME = 5;    // Sleep for some time
    ProgressBar pgr;
    int progress=0;
    Handler h=new Handler();

    boolean connected = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //Splash Updater
        this.requestWindowFeature(Window.FEATURE_NO_TITLE);    // Removes title bar
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);    // Removes notification bar

        setContentView(R.layout.activity_splash);
        pgr=(ProgressBar) findViewById(R.id.pgr);
        TextView versionCodeLabel=(TextView)findViewById(R.id.versionCode);
        TextView internet = (TextView) findViewById(R.id.internet);

        ConnectivityManager connectivityManager = (ConnectivityManager)getSystemService(Context.CONNECTIVITY_SERVICE);
        if(connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_MOBILE).getState() == NetworkInfo.State.CONNECTED ||
                connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_WIFI).getState() == NetworkInfo.State.CONNECTED) {
            //we are connected to a network
            connected = true;
        }
        if(connected==false){
           internet.setText("Offline-Mode");
        }


        try {
            double currentVersionCode=
                    1.6;
            versionCodeLabel.setText("Deine Beast Version: "+String.valueOf(currentVersionCode)+"A");

        }
        catch (Exception e) {
            Log.e("UpdaterDemoActivity", "An impossible exception", e);
        }
        UpdateRequest.Builder builder=new UpdateRequest.Builder(this);
        builder.setVersionCheckStrategy(buildVersionCheckStrategy())
                .setPreDownloadConfirmationStrategy(buildPreDownloadConfirmationStrategy())
                .setDownloadStrategy(buildDownloadStrategy())
                .setPreInstallConfirmationStrategy(buildPreInstallConfirmationStrategy())
                .execute();


        // Start timer and launch main activity
        IntentLauncher launcher = new IntentLauncher();
        launcher.start();
    }
    VersionCheckStrategy buildVersionCheckStrategy() {
        return(new SimpleHttpVersionCheckStrategy(
                "https://beast.example.invalid/s/fo3klx0nsq671mr/update.json?dl=1"));
    }
    ConfirmationStrategy buildPreDownloadConfirmationStrategy() {
// return(new ImmediateConfirmationStrategy());

        Notification n = new Notification.Builder(this)
                .setSmallIcon(android.R.drawable.stat_notify_chat)
                .setContentTitle("Update verfügbar")
                .setContentText("Drück mich um Update zu downloaden!")
                .setAutoCancel(true)
                .getNotification();
        return(new NotificationConfirmationStrategy(n));
    }
    DownloadStrategy buildDownloadStrategy() {
        if (Build.VERSION.SDK_INT>=11) {
            return(new InternalHttpDownloadStrategy());
        }
        return(new SimpleHttpDownloadStrategy());
    }
    ConfirmationStrategy buildPreInstallConfirmationStrategy() {
// return(new ImmediateConfirmationStrategy());
        Notification n = new Notification.Builder(this)
                .setSmallIcon(android.R.drawable.stat_notify_chat)
                .setContentTitle("Update ist bereit zur Installation")
                .setContentText("Drück mich um Update zu installieren!")
                .setAutoCancel(true)
                .getNotification();
        return(new NotificationConfirmationStrategy(n));
    }





    private class IntentLauncher extends Thread {
        @Override
        /**
         * Sleep for some time and than start new activity.
         */
        public void run() {
            for(int i=1;i<=10;i++) {
            try {
                // Sleeping
                    progress += 10;
                    pgr.setProgress(progress);
                     Thread.sleep(SLEEP_TIME * 40);

            } catch (Exception e) {
                Log.e(TAG, e.getMessage());
            }
            }

            // Start main activity
            Intent intent = new Intent(oUpdateActivity.this, Versio.class);
            oUpdateActivity.this.startActivity(intent);
            oUpdateActivity.this.finish();
        }

    }

}

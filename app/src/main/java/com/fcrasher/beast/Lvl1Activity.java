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


public class Lvl1Activity extends ActionBarActivity {
    //rwdf
    private Context context;
    private ReadWriteDeleteFiles rwfd = null;

    private TextView tw_min;

    ProgressBar pgr;
    int progress=0;
    private TextView desc;
    private Button go;

    Spinner spinner;

    void showToast(CharSequence msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lvl1);

        String extracted_hex = getSharedPreferences("COLOR_STYLE", 0).getString("BG_COLOR", "#EEEEEE");
        findViewById(R.id.lvl1).getRootView().setBackgroundColor(Color.parseColor(extracted_hex));

        tw_min = (TextView) findViewById(R.id.tw_min);
        desc = (TextView) findViewById(R.id.beschreibung);
        pgr=(ProgressBar) findViewById(R.id.progressBar);
        pgr.setVisibility(View.INVISIBLE);
        go = (Button) findViewById(R.id.go);



        //rwdf
        context = Lvl1Activity.this;
        rwfd = new ReadWriteDeleteFiles(context);

        //seekbar
        final SeekBar mySeekBar = (SeekBar) findViewById(R.id.seekBar);
        mySeekBar.setOnSeekBarChangeListener(customSeekBarListener);

        //Zauber
        tw_min.setVisibility(View.INVISIBLE);
        mySeekBar.setVisibility(View.INVISIBLE);

        //spinner
        spinner = (Spinner) findViewById(R.id.spinner);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
                R.layout.custom_spinner, Optionen);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    public void onItemSelected(
                            AdapterView<?> parent, View view, int position, long id) {
                        String auswahl = parent.getItemAtPosition(position).toString();
                        showToast("Deine Auswahl: " + auswahl);
                        desc.setText("Beschreibung:\n\n"+Beschreibung[position]);
                        if(position==1){
                            tw_min.setVisibility(View.VISIBLE);
                            mySeekBar.setVisibility(View.VISIBLE);
                        }
                        else{tw_min.setVisibility(View.INVISIBLE);
                            mySeekBar.setVisibility(View.INVISIBLE);}
                    }

                    public void onNothingSelected(AdapterView<?> parent) {
                        showToast("Spinner1: unselected");
                    }
                });

    }

    static final String[] Optionen = new String[] {
            "Gute Stimmung",
            "Konzentriert",
            "Entspannt",
            "Motiviert",
            "Müde",
            "Wach",
            "Strategisch",
            "Nachdenklich",
            "Flexibel",
            "Sozial",
            "Sachlich",
            "Ehrlich",
            "Kreativ",
            "Selbstbewusst",
            "Humorvoll",
            "Effizient",
            "Selbstbeherrschung",
            "Zeitwahrnehmung",
            "Reflexe",
            "Überzeugend",
    };

    static final String[] Beschreibung = new String[] {
            "Du wirst die ganze Zeit lang gut gelaunt sein.",
            "Du kannst dich richtig gut auf die wichtigen Sachen konzentrieren und nichts lenkt dich ab.",
            "Du wirst lockerer und kannst einfach mal abschalten.",
            "Du kriegst immer mehr Lust etwas zumachen, was du noch zu erledigen hast.",
            "Du kannst besser einschlafen",
            "Du wirst hellwach, als ob du grad richtig gut geschlafen hast.",
            "Du kannst besser Situationen abschätzen und Sachen im voraus planen.",
            "Du kannst dich voll und ganz auf Fragen einlassen, die du beantworten willst.",
            "Du kannst dich besser an die Umgebung anpassen.",
            "Sozialer - Beschreibung kommt noch..",
            "Du kannst sachlich denken und reden und wirst nicht von deinen Gefühlen beeinträchtigt.",
            "Du wirst ehrlicher zu allen sein.",
            "Kreativ",
            "Selbstbewusst",
            "Humorvoll",
            "Effizient",
            "Selbstbeherrschung",
            "Zeitwahrnehmung",
            "Reflexe",
            "Überzeugend"
    };

    public void changeOption(Spinner spinner) {
        if (spinner.isEnabled()) {
            spinner.setEnabled(false);
        } else {
            spinner.setEnabled(true);

        }
    }


    private SeekBar.OnSeekBarChangeListener customSeekBarListener =
            new SeekBar.OnSeekBarChangeListener() {
                @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    updateMinute(progress);
                }

                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {

                }

                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {

                }
            };

            private void updateMinute(int min){
                    tw_min.setText(min + " Minuten");
                if(min==0 || min==1){
                    tw_min.setText("1 Minute");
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

    public void click_go(View view){
        go.setEnabled(false);
        final CounterClass timer = new CounterClass(4400, 400);
        pgr.setVisibility(View.VISIBLE);
        timer.start();

    }


    @TargetApi(Build.VERSION_CODES.GINGERBREAD)
    @SuppressLint("NewApi")
    public class CounterClass extends CountDownTimer {

        public CounterClass(long millisInFuture, long countDownInterval) {
            super(millisInFuture, countDownInterval);
            // TODO Auto-generated constructor stub
        }

        @SuppressLint("NewApi")
        @TargetApi(Build.VERSION_CODES.GINGERBREAD)
        @Override
        public void onTick(long millisUntilFinished) {
            // TODO Auto-generated method stub

            long millis = millisUntilFinished;
            String hms = String.format("%02d:%02d",
                    TimeUnit.MILLISECONDS.toMinutes(millis) - TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(millis)),
                    TimeUnit.MILLISECONDS.toSeconds(millis) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(millis))-1);
                        progress += 10;
                        pgr.setProgress(progress);

        }

        @Override
        public void onFinish() {
            starter();

        }

    }
   void starter() {
       int pos = spinner.getSelectedItemPosition();
       String tracer = Optionen[pos];
       rwfd.addfile("Lvl;1;"+tracer,"archive");
       Random r = new Random();
       int i1 = r.nextInt(8 - 1) + 1;
       Intent intent=new Intent(Lvl1Activity.this, check.class);
       intent.putExtra("rand", i1);
       startActivity(intent);
       finish();


   }

}

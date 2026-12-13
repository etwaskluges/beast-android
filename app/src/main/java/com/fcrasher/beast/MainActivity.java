package com.fcrasher.beast;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.support.v7.app.ActionBarActivity;
import android.support.v7.app.ActionBar;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.support.v4.widget.DrawerLayout;
import android.widget.Button;
import android.widget.TextView;






public class MainActivity extends ActionBarActivity
        implements NavigationDrawerFragment.NavigationDrawerCallbacks {

    /**
     * Fragment managing the behaviors, interactions and presentation of the navigation drawer.
     */
    private NavigationDrawerFragment mNavigationDrawerFragment;

    /**
     * Used to store the last screen title. For use in {@link #restoreActionBar()}.
     */




    private CharSequence mTitle;
    private String myColor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        String extracted_hex = getSharedPreferences("COLOR_STYLE", 0).getString("BG_COLOR", "#EEEEEE");
        findViewById(R.id.drawer_layout).getRootView().setBackgroundColor(Color.parseColor(extracted_hex));
        myColor = extracted_hex;

        mNavigationDrawerFragment = (NavigationDrawerFragment)
                getSupportFragmentManager().findFragmentById(R.id.navigation_drawer);
        mTitle = getString(R.string.title_section1);

        // Set up the drawer.
        mNavigationDrawerFragment.setUp(
                R.id.navigation_drawer,
                (DrawerLayout) findViewById(R.id.drawer_layout));
    }

    @Override
    public void onNavigationDrawerItemSelected(int position) {

        Fragment objFragment = null;

        switch (position) {
            case 0:
                objFragment = new home_Fragment();
                mTitle = getString(R.string.title_section1);
                break;
            case 1:
                objFragment = new training_Fragment();
                mTitle = getString(R.string.title_section2);
                break;
            case 2:
                objFragment = new lernen_Fragment();
                mTitle = getString(R.string.title_section3);
                break;
            case 3:
                objFragment = new info_Fragment();
                mTitle = getString(R.string.title_section4);
                break;
            case 4:
                objFragment = new update_Fragment();
                mTitle = getString(R.string.title_section5);
                break;

        }

        // update the main content by replacing fragments
        FragmentManager fragmentManager = getSupportFragmentManager();
        fragmentManager.beginTransaction()
                .replace(R.id.container, objFragment)
                .commit();
    }



    public void restoreActionBar() {
        ActionBar actionBar = getSupportActionBar();
        actionBar.setNavigationMode(ActionBar.NAVIGATION_MODE_STANDARD);
        actionBar.setDisplayShowTitleEnabled(true);
        actionBar.setTitle(mTitle);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        frag_func();
        if (!mNavigationDrawerFragment.isDrawerOpen()) {
            // Only show items in the action bar relevant to this screen
            // if the drawer is not showing. Otherwise, let the drawer
            // decide what to show in the action bar.
            getMenuInflater().inflate(R.menu.main, menu);

            restoreActionBar();
            frag_func();



            return true;
        }

        return super.onCreateOptionsMenu(menu);
    }

    private void frag_func() {
        TextView home = (TextView) findViewById(R.id.t_home);
        if (home != null) {
            home.setText(Html.fromHtml(getString(R.string.layout_home)));
        }

        Button start = (Button) findViewById(R.id.sthyp);
        if (start != null) {
            start.setEnabled(true);
        }

        Button account = (Button) findViewById(R.id.profil_info);
        if (account != null) {
            account.setVisibility(View.GONE);
        }
    }

    public void hypno(View view) {
        startActivity(new Intent(this, Hypnose.class));

    }
    public String getMyData() {
        return myColor;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            startActivity(new Intent(this, einstellungenActivity.class));
            return true;
        }
        if (id == R.id.action_feedback) {
            startActivity(new Intent(this, feedbackActivity.class));
            return true;
        }
        if (item.getItemId() == R.id.action_example) {
            finish();
            startActivity(getIntent());

            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    /**
     * A placeholder fragment containing a simple view.
     */
    public static class PlaceholderFragment extends Fragment {
        /**
         * The fragment argument representing the section number for this
         * fragment.
         */
        private static final String ARG_SECTION_NUMBER = "section_number";

        /**
         * Returns a new instance of this fragment for the given section
         * number.
         */
        public static PlaceholderFragment newInstance(int sectionNumber) {
            PlaceholderFragment fragment = new PlaceholderFragment();
            Bundle args = new Bundle();
            args.putInt(ARG_SECTION_NUMBER, sectionNumber);
            fragment.setArguments(args);
            return fragment;
        }

        public PlaceholderFragment() {
        }

        @Override
        public View onCreateView(LayoutInflater inflater, ViewGroup container,
                                 Bundle savedInstanceState) {
            View rootView = inflater.inflate(R.layout.fragment_main, container, false);
            return rootView;
        }

        @Override
        public void onAttach(Activity activity) {
            super.onAttach(activity);

    }



}}

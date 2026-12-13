package com.fcrasher.beast;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/**
 * Created by Alex on 14.03.2015.
 */
public class lernen_Fragment extends android.support.v4.app.Fragment {
    View rootview;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rootview = inflater.inflate(R.layout.lernen_layout, container, false);
        return rootview;

    }
}

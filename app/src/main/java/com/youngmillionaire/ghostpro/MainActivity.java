package com.youngmillionaire.ghostpro;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25, 25, 25, 25);
        layout.setBackgroundColor(Color.rgb(12, 12, 12));

        TextView title = new TextView(this);
        title.setText("YOUNG MILLIONAIRE");
        title.setTextColor(Color.RED);
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("GHOST PRO+ V2");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(30);
        subtitle.setGravity(Gravity.CENTER);

        TextView status = new TextView(this);
        status.setText("ACCU MARKETS | DEMO MODE");
        status.setTextColor(Color.GREEN);
        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);

        Button signals = new Button(this);
        signals.setText("VIEW TRADING SIGNALS");

        Button demo = new Button(this);
        demo.setText("DEMO TRADING");

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(status);
        layout.addView(signals);
        layout.addView(demo);

        setContentView(layout);
    }
}

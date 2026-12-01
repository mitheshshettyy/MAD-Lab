package com.example.p3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.BatteryManager;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ProgressBar pb;
    TextView t;
    BroadcastReceiver b;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        t = findViewById(R.id.textView);
        pb = findViewById(R.id.progressBar);

        b = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                int level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, 0);
                t.setText("Battery level: "+level);
                pb.setProgress(level);
                ConstraintLayout res = findViewById(R.id.main);

                if(level>60){
                    res.setBackgroundColor(Color.GREEN);
                } else if (level>20) {
                    res.setBackgroundColor(Color.BLUE);
                } else if (level<20) {
                    res.setBackgroundColor(Color.RED);
                }
            }
        };
    }

    protected void onStart(){
        registerReceiver(b, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        super.onStart();
    }

    protected void onStop(){
        super.onStop();
        unregisterReceiver(b);
    }
}
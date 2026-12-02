package com.example.p2;

import static android.icu.lang.UCharacter.GraphemeClusterBreak.T;

import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.jetbrains.annotations.Async;

public class MainActivity extends AppCompatActivity {

    ProgressBar pb;
    Button b;
    TextView t;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        t = findViewById(R.id.textView);
        b = findViewById(R.id.button);
        pb = findViewById(R.id.progressBar);

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                T t1 = new T();
                t1.execute("100");
            }

            class T extends AsyncTask<String,Integer,String>{
                protected void onPreExecute(){
                    super.onPreExecute();
                }

                protected String doInBackground(String... strings){
                    int max = Integer.parseInt(strings[0]);
                    int i=0;

                    while(i<max){
                        try{
                            Thread.sleep(1000);
                        }catch(InterruptedException e){
                            e.printStackTrace();
                        }
                        i++;
                        publishProgress(i);
                    }
                    return null;
                }

                protected void onProgressUpdate(Integer... values){
                    pb.setProgress(values[0]);
                    t.setText(values[0].toString());
                    super.onProgressUpdate(values);
                }
            }
        });
    }
}
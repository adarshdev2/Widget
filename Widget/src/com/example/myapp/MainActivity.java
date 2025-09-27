package com.example.widget;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import android.app.Activity;

public class MainActivity extends Activity {

    int ch = 1;
    float font = 30f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final TextView textView_gac = (TextView) findViewById(R.id.text_gac);
        Button button_font = (Button) findViewById(R.id.button_font);
        Button button_color = (Button) findViewById(R.id.button_color);

        // Font size changer
        button_font.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                textView_gac.setTextSize(font);
                font += 5f;
                if (font >= 50f) {  // safer than == check
                    font = 30f;
                }
            }
        });

        // Color changer
        button_color.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (ch) {
                    case 1:
                        textView_gac.setTextColor(Color.RED);
                        break;
                    case 2:
                        textView_gac.setTextColor(Color.GREEN);
                        break;
                    case 3:
                        textView_gac.setTextColor(Color.BLUE);
                        break;
                    case 4:
                        textView_gac.setTextColor(Color.CYAN);
                        break;
                    case 5:
                        textView_gac.setTextColor(Color.YELLOW);
                        break;
                    case 6:
                        textView_gac.setTextColor(Color.MAGENTA);
                        break;
                }
                ch++;
                if (ch == 7) {
                    ch = 1;
                }
            }
        });
    }
}

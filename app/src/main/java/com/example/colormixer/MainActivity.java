package com.example.colormixer;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity{

    private SeekBar redscroller, greenscroller, bluescroller;
    private View colorPreview;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        redscroller = findViewById(R.id.redscroller);
        greenscroller = findViewById(R.id.greenscroller);
        bluescroller = findViewById(R.id.bluescroller);
        colorPreview = findViewById(R.id.colorPreview);

        SeekBar.OnSeekBarChangeListener colorChangeListener = new SeekBar.OnSeekBarChangeListener(){
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser){
                updateColor();
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar){}
            @Override public void onStopTrackingTouch(SeekBar seekBar){}
        };

        redscroller.setOnSeekBarChangeListener(colorChangeListener);
        greenscroller.setOnSeekBarChangeListener(colorChangeListener);
        bluescroller.setOnSeekBarChangeListener(colorChangeListener);
    }

    private void updateColor(){
        int r = redscroller.getProgress();
        int g = greenscroller.getProgress();
        int b = bluescroller.getProgress();

        int color = Color.rgb(r, g, b);

        colorPreview.setBackgroundColor(color);
    }
}
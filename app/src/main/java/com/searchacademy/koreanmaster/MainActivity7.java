package com.searchacademy.koreanmaster;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity7 extends AppCompatActivity {

    Button g1;
    Button g2;
    Button g3;
    Button g4;
    Button g5;
    Button g6;
    Button g7;
    Button g8;
    Button g9;
    Button g10;

    TextView txtMarquee3;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main7);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


//স্বাগতম!সকল বেসিক ক্লাস টেকনিকের মাধ্যমে শিখুন।
        txtMarquee3 = findViewById(R.id.marqueeText3);
        txtMarquee3.setSelected(true);


        g1 = findViewById(R.id.g1);
        g2 = findViewById(R.id.g2);
        g3 = findViewById(R.id.g3);
        g4 = findViewById(R.id.g4);
        g5 = findViewById(R.id.g5);
        g6 = findViewById(R.id.g6);
        g7 = findViewById(R.id.g7);
        g8 = findViewById(R.id.g8);
        g9 = findViewById(R.id.g9);
        g10 = findViewById(R.id.g10);


        g1.setOnClickListener(v -> {

            String url = "https://youtu.be/Q3a-UiVtAeY";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });


        g2.setOnClickListener(v -> {

            String url = "https://youtu.be/Q3a-UiVtAeY";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });


        g3.setOnClickListener(v -> {

            String url = "https://youtu.be/Q3a-UiVtAeY";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });


        g4.setOnClickListener(v -> {

            String url = "https://youtu.be/Q3a-UiVtAeY";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });


        g5.setOnClickListener(v -> {

            String url = "https://youtu.be/Q3a-UiVtAeY";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });


        g6.setOnClickListener(v -> {

            String url = "https://youtu.be/Q3a-UiVtAeY";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });


        g7.setOnClickListener(v -> {

            String url = "https://youtu.be/Q3a-UiVtAeY";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });


        g8.setOnClickListener(v -> {

            String url = "https://youtu.be/Q3a-UiVtAeY";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });


        g9.setOnClickListener(v -> {

            String url = "https://youtu.be/Q3a-UiVtAeY";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });


        g10.setOnClickListener(v -> {

            String url = "https://youtu.be/Q3a-UiVtAeY";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });


    }
}

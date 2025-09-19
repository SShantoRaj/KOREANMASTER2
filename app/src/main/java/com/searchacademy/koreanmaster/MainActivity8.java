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

public class MainActivity8 extends AppCompatActivity {


    Button button1;
    Button button2;

    TextView txtMarquee3;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main8);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


//স্বাগতম!সকল বেসিক ক্লাস টেকনিকের মাধ্যমে শিখুন।
        txtMarquee3 = findViewById(R.id.marqueeText3);
        txtMarquee3.setSelected(true);


        button1 = findViewById(R.id.t1);

        button1.setOnClickListener(v -> {

            String url = "https://youtu.be/Q3a-UiVtAeY";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });


        button2 = findViewById(R.id.t2);
        button2.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity8.this, MainActivity_textbookopen9.class);
            startActivity(intent);
        });


    }
}

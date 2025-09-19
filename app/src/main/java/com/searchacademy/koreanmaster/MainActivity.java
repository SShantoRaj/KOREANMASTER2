package com.searchacademy.koreanmaster;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button  button1;
    Button  button2;
    Button  button3;
    Button  button4;
    Button  button5;
    Button  button6;
    Button  button7;




    TextView txtMarquee;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        //হ্যালো, আমি এস শান্ত রাজ। আপনারা ইপিএস এর সকল তথ্য এই অ্যাপস এর
        txtMarquee = findViewById(R.id.marqueeText);
        txtMarquee.setSelected(true);


        button1 = findViewById(R.id.d1);
        button1.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            startActivity(intent);
        });


        button2 = findViewById(R.id.d2);
        button2.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, MainActivity4.class);
            startActivity(intent);
        });



        button3 = findViewById(R.id.d3);
        button3.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, MainActivity3.class);
            startActivity(intent);
        });


        button4 = findViewById(R.id.d6);
        button4.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, MainActivity5.class);
            startActivity(intent);
        });


        button5 = findViewById(R.id.d5);
        button5.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, MainActivity7.class);
            startActivity(intent);
        });


        button6 = findViewById(R.id.d8);
        button6.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, MainActivity6.class);
            startActivity(intent);
        });


        button7 = findViewById(R.id.d9);
        button7.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, MainActivity8.class);
            startActivity(intent);
        });


    }
}


package com.searchacademy.koreanmaster;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {



    Button ex11;
    Button ex22;
    Button ex33;
    Button ex44;
    Button ex55;

    TextView txtMarquee2;





    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });




//হ্যালো, আমি এস শান্ত রাজ। আপনারা ইপিএস এর সকল তথ্য এই অ্যাপস এর মাধ্যমে পেয়ে যাবেন। শুধু তাই নয় ইপিএস এর সকল পরীক্ষাগুলো বিনামূল্যে এই অ্যাপস এর মাধ্য
        txtMarquee2 = findViewById(R.id.marqueeText2);
        txtMarquee2.setSelected(true);





        ex11 = findViewById(R.id.ex11);
        ex11.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity2.this,Genaralexam2.class);
            startActivity(intent);
        });





        ex22 = findViewById(R.id.ex22);
        ex22.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity2.this,Genaralexam2.class);
            startActivity(intent);
        });




        ex33 = findViewById(R.id.ex33);
        ex33.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity2.this,Genaralexam2.class);
            startActivity(intent);
        });



        ex44 = findViewById(R.id.ex44);
        ex44.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity2.this,Genaralexam2.class);
            startActivity(intent);
        });





        ex55 = findViewById(R.id.ex55);
        ex55.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity2.this,Genaralexam2.class);
            startActivity(intent);
        });






    }
}

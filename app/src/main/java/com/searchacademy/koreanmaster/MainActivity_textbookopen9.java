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

public class MainActivity_textbookopen9 extends AppCompatActivity {

    Button tl1;
    Button tl2;
    Button tl3;
    Button tl4;
    Button tl5;
    Button tl6;
    Button tl7;
    Button tl8;
    Button tl9;
    Button tl10;
    Button tl11;
    Button tl12;
    Button tl13;
    Button tl14;
    Button tl15;
    Button tl16;
    Button tl17;
    Button tl18;
    Button tl19;
    Button tl20;
    Button tl21;
    Button tl22;
    Button tl23;
    Button tl24;
    Button tl25;
    Button tl26;
    Button tl27;
    Button tl28;
    Button tl29;
    Button tl30;
    Button tl31;
    Button tl32;
    Button tl33;
    Button tl34;
    Button tl35;
    Button tl36;
    Button tl37;
    Button tl38;
    Button tl39;
    Button tl40;
    Button tl41;
    Button tl42;
    Button tl43;
    Button tl44;
    Button tl45;
    Button tl46;
    Button tl47;
    Button tl48;
    Button tl49;
    Button tl50;
    Button tl51;
    Button tl52;
    Button tl53;
    Button tl54;
    Button tl55;
    Button tl56;
    Button tl57;
    Button tl58;
    Button tl59;
    Button tl60;


    TextView txtMarquee3;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_textbookopen9);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


//স্বাগতম!সকল বেসিক ক্লাস টেকনিকের মাধ্যমে শিখুন।
        txtMarquee3 = findViewById(R.id.marqueeText3);
        txtMarquee3.setSelected(true);


        tl1 = findViewById(R.id.tl1);
        tl2 = findViewById(R.id.tl2);
        tl3 = findViewById(R.id.tl3);
        tl4 = findViewById(R.id.tl4);
        tl5 = findViewById(R.id.tl5);
        tl6 = findViewById(R.id.tl6);
        tl7 = findViewById(R.id.tl7);
        tl8 = findViewById(R.id.tl8);
        tl9 = findViewById(R.id.tl9);
        tl10 = findViewById(R.id.tl10);
        tl11 = findViewById(R.id.tl11);
        tl12 = findViewById(R.id.tl12);
        tl13 = findViewById(R.id.tl13);
        tl14 = findViewById(R.id.tl14);
        tl15 = findViewById(R.id.tl15);
        tl16 = findViewById(R.id.tl16);
        tl17 = findViewById(R.id.tl17);
        tl18 = findViewById(R.id.tl18);
        tl19 = findViewById(R.id.tl19);
        tl20 = findViewById(R.id.tl20);
        tl21 = findViewById(R.id.tl21);
        tl22 = findViewById(R.id.tl22);
        tl23 = findViewById(R.id.tl23);
        tl24 = findViewById(R.id.tl24);
        tl25 = findViewById(R.id.tl25);
        tl26 = findViewById(R.id.tl26);
        tl27 = findViewById(R.id.tl27);
        tl28 = findViewById(R.id.tl28);
        tl29 = findViewById(R.id.tl29);
        tl30 = findViewById(R.id.tl30);
        tl31 = findViewById(R.id.tl31);
        tl32 = findViewById(R.id.tl32);
        tl33 = findViewById(R.id.tl33);
        tl34 = findViewById(R.id.tl34);
        tl35 = findViewById(R.id.tl35);
        tl36 = findViewById(R.id.tl36);
        tl37 = findViewById(R.id.tl37);
        tl38 = findViewById(R.id.tl38);
        tl39 = findViewById(R.id.tl39);
        tl40 = findViewById(R.id.tl40);
        tl41 = findViewById(R.id.tl41);
        tl42 = findViewById(R.id.tl42);
        tl43 = findViewById(R.id.tl43);
        tl44 = findViewById(R.id.tl44);
        tl45 = findViewById(R.id.tl45);
        tl46 = findViewById(R.id.tl46);
        tl47 = findViewById(R.id.tl47);
        tl48 = findViewById(R.id.tl48);
        tl49 = findViewById(R.id.tl49);
        tl50 = findViewById(R.id.tl50);
        tl51 = findViewById(R.id.tl51);
        tl52 = findViewById(R.id.tl52);
        tl53 = findViewById(R.id.tl53);
        tl54 = findViewById(R.id.tl54);
        tl55 = findViewById(R.id.tl55);
        tl56 = findViewById(R.id.tl56);
        tl57 = findViewById(R.id.tl57);
        tl58 = findViewById(R.id.tl58);
        tl59 = findViewById(R.id.tl59);
        tl60 = findViewById(R.id.tl60);


        tl1.setOnClickListener(v -> {

            String url = "https://youtu.be/Q3a-UiVtAeY";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });


        tl2.setOnClickListener(v -> {

            String url = "https://youtu.be/fOYrMmMJ1aM";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl3.setOnClickListener(v -> {

            String url = "https://youtu.be/mq-2ee-tJJE";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl4.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl5.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl6.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl7.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl8.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl9.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl10.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl11.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl12.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl13.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });
        tl14.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });
        tl15.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });
        tl16.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl17.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });
        tl18.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });
        tl19.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });
        tl20.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl21.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl22.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl23.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl24.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl25.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl26.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl27.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl28.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl29.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });
        tl30.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl31.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl32.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl33.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl34.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl35.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl36.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl37.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });



        tl38.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl39.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });




        tl40.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl41.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });
        tl42.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });
        tl43.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl44.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl45.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl46.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl47.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl48.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl49.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl50.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl51.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl52.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl53.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl54.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl55.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });

        tl56.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl57.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl58.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl59.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


        tl60.setOnClickListener(v -> {

            String url = "https://youtu.be/dk_3uIMWHgc";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);

        });


    }
}

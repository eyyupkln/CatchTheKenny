package com.example.catchthekenny;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView textView ;
    TextView scoreText ;
    int counter;

    ImageView imageview ;
    ImageView imageview2 ;
    ImageView imageview3 ;
    ImageView imageview4 ;
    ImageView imageview5 ;
    ImageView imageview6 ;
    ImageView imageview7;
    ImageView imageview8 ;
    ImageView imageview9 ;
    ImageView [] imagearray ;
    Handler handler ;
    Runnable runnable ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        textView = findViewById(R.id.textView3);
        scoreText = findViewById(R.id.textView);

        imageview = findViewById(R.id.imageView);
        imageview2 = findViewById(R.id.imageView2);
        imageview3 = findViewById(R.id.imageView3);
        imageview4 = findViewById(R.id.imageView4);
        imageview5 = findViewById(R.id.imageView5);
        imageview6 = findViewById(R.id.imageView6);
        imageview7 = findViewById(R.id.imageView7);
        imageview8 = findViewById(R.id.imageView8);
        imageview9 = findViewById(R.id.imageView9);
        imagearray = new ImageView[] {imageview,imageview2,imageview3,imageview4,imageview5,imageview6,imageview7,imageview8,imageview9} ;
        hideimage();
        counter=0;

         new CountDownTimer(10000,1000){

             @Override
             public void onFinish() {
                 scoreText.setText("Finished!");
                    handler.removeCallbacks(runnable);
                     for (ImageView image : imagearray){
                         image.setVisibility(View.INVISIBLE);
                     }
                 AlertDialog.Builder alert = new AlertDialog.Builder(MainActivity.this);
                  alert.setTitle("Restart?");
                  alert.setMessage("Do you want to restart?");
                  alert.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                      @Override
                      public void onClick(DialogInterface dialog, int which) {
                          Intent intent= getIntent();
                          finish();
                          startActivity(intent);
                      }
                  });
                  alert.setNegativeButton("No", new DialogInterface.OnClickListener() {
                      @Override
                      public void onClick(DialogInterface dialog, int which) {
                          Toast.makeText(MainActivity.this,"Game Over!!",Toast.LENGTH_SHORT).show();
                      }
                  });
                  alert.show();
             }
             @Override
             public void onTick(long millisUntilFinished) {
                 scoreText.setText("Time:" + millisUntilFinished/1000);
             }
         }.start();

    }

    public void increaseScore (View view ){
        counter ++;
        textView.setText("Score:" + counter);
    }

    public void hideimage(){
        handler = new Handler();

        runnable = new Runnable() {
            @Override
            public void run() {
                for (ImageView image : imagearray){
                    image.setVisibility(View.INVISIBLE);
                }

                Random rnd = new Random();
                int i = rnd.nextInt(9);
                imagearray[i] .setVisibility(View.VISIBLE);
                handler.postDelayed(this,500);
            }
        };

        handler.post(runnable);
    }
}
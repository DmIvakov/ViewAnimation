package com.example.viewanimation;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
    }

    public void disappear(View view) {
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.animation1);
        ImageView img = findViewById(R.id.img);

        img.startAnimation(animation);
    }

    public void appear(View view) {
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.animation2);
        ImageView img = findViewById(R.id.img);

        img.startAnimation(animation);
    }

    public void rotate(View view) {
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.animation3);
        ImageView img = findViewById(R.id.img);

        img.startAnimation(animation);
    }

    public void scaleUp(View view) {
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.animation4);
        ImageView img = findViewById(R.id.img);

        img.startAnimation(animation);
    }

    public void scaleDown(View view) {
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.animation5);
        ImageView img = findViewById(R.id.img);

        img.startAnimation(animation);
    }

    public void translate(View view) {
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.animation6);
        ImageView img = findViewById(R.id.img);

        img.startAnimation(animation);
    }
}
package com.dev.convertor;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.card.MaterialCardView;

public class SecondActivity extends AppCompatActivity {


    MaterialCardView cardView1,cardView2,cardView3,cardView4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Removed EdgeToEdge to allow theme status bar color to show
        setContentView(R.layout.activity_second);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        cardView1 = (MaterialCardView) findViewById(R.id.b_to_d);
        cardView2 = (MaterialCardView) findViewById(R.id.d_to_b);
        cardView3 = (MaterialCardView) findViewById(R.id.b_to_o);
        cardView4 = (MaterialCardView) findViewById(R.id.o_to_b);

        animateCard(cardView1, 0);
        animateCard(cardView2, 200);
        animateCard(cardView3, 400);
        animateCard(cardView4, 600);

        setcardclick(cardView1, 0);
        setcardclick(cardView2, 1);
        setcardclick(cardView3, 2);
        setcardclick(cardView4, 3);
    }
    public void setcardclick(View view,int tabindex) {
            view.setOnClickListener(v -> {
                Intent intent = new Intent(SecondActivity.this, MainActivity.class);
                intent.putExtra("target_tab", tabindex);
                startActivity(intent);
            });
    }

    private void animateCard(View view, int delay){
        Animation anim = AnimationUtils.loadAnimation(this,R.anim.card_animation);
        anim.setStartOffset(delay);
        view.startAnimation(anim);
    }
}
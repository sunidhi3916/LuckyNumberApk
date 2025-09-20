package com.learnings.luckynumber;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Intent i = getIntent();
        String name = i.getStringExtra("name");

        Button btn2=findViewById(R.id.btn2);
        TextView txt2=findViewById(R.id.num);

        int random=generateRandomNumbers();
        txt2.setText(""+ random);
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                shareData(name,random);

            }
        });
    }
        public int generateRandomNumbers ()
        {
            Random rand = new Random();
            int ret=rand.nextInt(1000);
            return ret;
        }
        public void shareData(String name,int rand)
        {
            Intent intent=new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_SUBJECT,name+"got lucky today!");
            intent.putExtra(Intent.EXTRA_TEXT,name+" lucky Number is:"+rand);
            startActivity(Intent.createChooser(intent,"choose a platform"));
        }
    }
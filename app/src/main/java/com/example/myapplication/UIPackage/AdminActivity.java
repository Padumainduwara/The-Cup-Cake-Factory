package com.example.myapplication.UIPackage;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.myapplication.R;

public class AdminActivity extends AppCompatActivity {

    Button ButtonCallCategory, ButtonCallProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        ButtonCallCategory=(Button) findViewById(R.id.btnCallCategory);
        ButtonCallProduct=(Button) findViewById(R.id.btnCallProduct);

        ButtonCallCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                  Intent intentCategory = new Intent(AdminActivity.this,CategoryActivity.class);
                  startActivity(intentCategory);
            }
        });

        ButtonCallProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentProduct = new Intent(AdminActivity.this,ProductActivity.class);
                startActivity(intentProduct);
            }
        });


    }
}
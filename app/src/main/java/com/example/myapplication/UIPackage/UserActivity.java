package com.example.myapplication.UIPackage;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.myapplication.R;

public class UserActivity extends AppCompatActivity {
Button ButtonCallInvoice,ButtonViewProduct;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        ButtonCallInvoice=(Button) findViewById(R.id.btnCall_Invoice);
        ButtonViewProduct=(Button) findViewById(R.id.btnViewProduct);


        ButtonCallInvoice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentInvoice = new Intent(UserActivity.this, InvoiceActivity.class);
                startActivity(intentInvoice);
            }
        });
        ButtonViewProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentViewProduct = new  Intent(UserActivity.this,ViewProductActivity.class);

                startActivity(intentViewProduct);
            }
        });


    }
}
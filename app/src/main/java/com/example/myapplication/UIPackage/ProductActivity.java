package com.example.myapplication.UIPackage;

import androidx.annotation.ArrayRes;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.myapplication.Adapter.ProductClass;
import com.example.myapplication.DBClass.DBHelper;
import com.example.myapplication.R;

import java.util.Vector;

public class ProductActivity extends AppCompatActivity {

    EditText EditTextProductId,EditTextProductName, EditTextPrice, EditTextQuantity;
    Button ButtonAddProduct;

    Spinner SpinnerCategory;

    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);

        dbHelper=new DBHelper(this);
        dbHelper.OpenDB();
        EditTextProductId=(EditText) findViewById(R.id.txt_P_ProductId);
        EditTextProductName=(EditText) findViewById(R.id.txt_P_ProductName);
        EditTextPrice=(EditText) findViewById(R.id.txt_P_Price);
        EditTextQuantity=(EditText) findViewById(R.id.txt_P_Quantity);
        SpinnerCategory=(Spinner) findViewById(R.id.sp_P_Category) ;
        ButtonAddProduct=(Button) findViewById(R.id.btn_P_AddProduct);


        Vector<String> vecCategory=dbHelper.getCategory_Name();

        ArrayAdapter ad =new ArrayAdapter(
                this, android.R.layout.simple_spinner_item,vecCategory);
        ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        SpinnerCategory.setAdapter(ad);


        ButtonAddProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(EditTextProductId.getText().toString().isEmpty() ||
                        EditTextProductName.getText().toString().isEmpty()  ||
                        EditTextPrice.getText().toString().isEmpty() ||
                        EditTextQuantity.getText().toString().isEmpty()  )
                {
                    Toast.makeText(getApplicationContext(),"Fields Can't be blank",
                            Toast.LENGTH_LONG).show();
                }
                else {
                    String CategoryId = dbHelper.getCategory_Id
                            (SpinnerCategory.getSelectedItem().toString());

                    ProductClass  product = new ProductClass
                            (EditTextProductId.getText().toString(),
                                    EditTextProductName.getText().toString(),CategoryId,
                                    Integer.parseInt(EditTextPrice.getText().toString()),
                                    Integer.parseInt(EditTextQuantity.getText().toString()));

                    if (dbHelper.InsertProduct(product)) {
                        Toast.makeText(getApplicationContext(), "New Product insert",
                                Toast.LENGTH_LONG).show();

                    } else {
                        Toast.makeText(getApplicationContext(), " Failed",
                                Toast.LENGTH_LONG).show();

                    }
                }
            }
        });

    }
}
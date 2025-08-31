package com.example.myapplication.UIPackage;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;

import com.example.myapplication.Adapter.ProductClass;
import com.example.myapplication.DBClass.DBHelper;
import com.example.myapplication.R;

import java.util.ArrayList;

public class ViewProductActivity extends AppCompatActivity {

    ListView ListViewProduct;
    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_product);


        dbHelper=new DBHelper(this);
        dbHelper.OpenDB();
        ListViewProduct=(ListView) findViewById(R.id.lst_V_ViewProducts);

        ArrayList<String> theList=new ArrayList<>();
        Cursor cursor=dbHelper.SearchProduct();
        if (cursor.getCount()==0)
        {
            Toast.makeText(getApplicationContext(), "No Data Found", Toast.LENGTH_LONG).show();
        }
        else
        {
            while (cursor.moveToNext())
            {
                theList.add(cursor.getString(0));
                ListAdapter listAdapter=new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1,theList);
                ListViewProduct.setAdapter(listAdapter);
            }
        }
        ListViewProduct.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {


               String productId="P00"+String.valueOf(position+1);//0+1=1= P001
                Toast.makeText(ViewProductActivity.this, productId, Toast.LENGTH_SHORT).show();
                ArrayList<ProductClass> productList= dbHelper.SearchProduct(productId);//P001
                if(productList.size()!=0)
                {
                    Intent intentViewList =
                            new Intent(ViewProductActivity.this,
                                    ViewProductInfoActivity.class);
                    ProductClass product = productList.get(0);
                    intentViewList.putExtra("ProductID", product.getProductID());//P001
                    intentViewList.putExtra("ProductName", product.getProductName());//
                    intentViewList.putExtra("CategoryID",product.getCategoryID());
                    intentViewList.putExtra("Price",String.valueOf(product.getPrice()));
                    intentViewList.putExtra("Quantity",String.valueOf(
                            product.getQuantity()));
                    startActivity(intentViewList);
                }


            }
        });





    }
}
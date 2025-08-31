package com.example.myapplication.UIPackage;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.myapplication.Adapter.CategoryClass;
import com.example.myapplication.DBClass.DBHelper;
import com.example.myapplication.R;

public class CategoryActivity extends AppCompatActivity {

    EditText EditTextCategoryId,EditTextCategoryName;
    Button ButtonAddCategory;

    private DBHelper dbHelper;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        dbHelper=new DBHelper(this);
        dbHelper.OpenDB();
        EditTextCategoryId=(EditText) findViewById(R.id.txt_C_CategoryId);
        EditTextCategoryName=(EditText) findViewById(R.id.txt_C_CategoryName);
        ButtonAddCategory=(Button) findViewById(R.id.btn_C_AddCategory);

        ButtonAddCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(EditTextCategoryId.getText().toString().isEmpty()||
                        EditTextCategoryName.getText().toString().isEmpty())
                {
                    Toast.makeText(getApplicationContext(),"Field cannot be empty",Toast.LENGTH_LONG).show();
                }
                else
                {
                    CategoryClass category= new CategoryClass(
                            EditTextCategoryId.getText().toString(),
                                    EditTextCategoryName.getText().toString());

                    if(dbHelper.CreateNewCategory(category))
                    {
                        Toast.makeText(getApplicationContext(),"New Category Insert",Toast.LENGTH_LONG).show();
                    }
                    else
                    {
                        Toast.makeText(getApplicationContext(),"Failed",Toast.LENGTH_LONG).show();
                    }
                }

            }
        });

    }
}
package com.example.myapplication.UIPackage;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.myapplication.Adapter.UserClass;
import com.example.myapplication.DBClass.DBHelper;
import com.example.myapplication.R;

public class RegisterActivity extends AppCompatActivity {

    EditText EditTextUserId, EditTextPassword, EditTextConfirmPassword;

    Button ButtonRegister;

    Spinner SpinnerUserType;

    private DBHelper dbHelper;

    String UserType[]={"Admin","User"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditTextUserId=(EditText)findViewById(R.id.txt_R_UserId);
        EditTextPassword=(EditText) findViewById(R.id.txt_R_Password);
        EditTextConfirmPassword=(EditText) findViewById(R.id.txt_R_ConfirmPassword);
        SpinnerUserType=(Spinner) findViewById(R.id.sp_R_UserType);
        ButtonRegister=(Button) findViewById(R.id.btn_R_Register);

        dbHelper= new DBHelper(this);
        dbHelper.OpenDB();
        ArrayAdapter ad =new ArrayAdapter(
                this, android.R.layout.simple_spinner_item,UserType);
        ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        SpinnerUserType.setAdapter(ad);
        ButtonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(EditTextUserId.getText().toString().isEmpty() || EditTextPassword.getText().toString().isEmpty() || EditTextConfirmPassword.getText().toString().isEmpty())
                {
                    Toast.makeText(getApplicationContext(), "Fields Can't be Blank", Toast.LENGTH_LONG).show();
                }
                else if (EditTextPassword.getText().toString().length()<3)
                {
                    Toast.makeText(getApplicationContext(), "Password must have more than 3 characters", Toast.LENGTH_LONG).show();
                }
                else if (! EditTextPassword.getText().toString().equals(EditTextConfirmPassword.getText().toString()))
                {
                    Toast.makeText(getApplicationContext(), "Password and Confirm Password should match Login", Toast.LENGTH_LONG).show();
                }
                else
                {
                    UserClass userClass= new UserClass(EditTextUserId.getText().toString(), EditTextPassword.getText().toString(), EditTextConfirmPassword.getText().toString(), SpinnerUserType.getSelectedItem().toString());

                    if(dbHelper.CreateNewUser(userClass)){
                        Toast.makeText(getApplicationContext(), "User Created", Toast.LENGTH_LONG).show();
                        Intent intentLogin=new Intent(RegisterActivity.this,LoginActivity.class);
                        startActivity(intentLogin);
                        Toast.makeText(getApplicationContext(), EditTextUserId.getText().toString()+ "has login as " + SpinnerUserType.getSelectedItem().toString(), Toast.LENGTH_LONG).show();
                    }
                    else
                    {
                        Toast.makeText(getApplicationContext(), "User Creation Failed", Toast.LENGTH_LONG).show();
                    }
                }
            }



        });


    }
}
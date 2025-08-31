package com.example.myapplication.UIPackage;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.myapplication.Adapter.UserClass;
import com.example.myapplication.DBClass.DBHelper;
import com.example.myapplication.R;

import java.util.ArrayList;

public class LoginActivity extends AppCompatActivity {

    EditText EditTextUserId,EditTextPassword;
    Button ButtonLogin;

    Spinner SpinnerUserType;

    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper=new DBHelper(this);
        dbHelper.OpenDB();
        EditTextUserId=(EditText) findViewById(R.id.txt_L_UserId);
        EditTextPassword=(EditText) findViewById(R.id.txt_L_Password);
        ButtonLogin=(Button) findViewById(R.id.btn_L_Login);


        ButtonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<UserClass> userDetails=
                        dbHelper.ValidLogin(EditTextUserId.getText().toString(),
                                EditTextPassword.getText().toString());

                if(userDetails.size()!=0)
                {
                    UserClass user=userDetails.get(0);
                    String UserType= user.getUserType();//Admin

                    Toast.makeText(getApplicationContext(),"Login Successful", Toast.LENGTH_LONG).show();
                    if(UserType.equals("Admin"))
                    {
                        Intent intentAdmin =
                                new Intent(LoginActivity.this,
                                        AdminActivity.class);
                        startActivity(intentAdmin);
                    }
                    if(UserType.equals("User"))
                    {
                        Intent intentUser =
                                new Intent(LoginActivity.this,
                                        UserActivity.class);
                        startActivity(intentUser);
                    }
                }
                else {
                    Toast.makeText(getApplicationContext(),"Invalid User ID or Password", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
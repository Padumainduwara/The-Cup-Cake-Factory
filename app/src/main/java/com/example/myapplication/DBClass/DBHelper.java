package com.example.myapplication.DBClass;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.myapplication.Adapter.CategoryClass;
import com.example.myapplication.Adapter.InvoiceClass;
import com.example.myapplication.Adapter.ProductClass;
import com.example.myapplication.Adapter.UserClass;

import java.io.StringBufferInputStream;
import java.util.ArrayList;
import java.util.Vector;

import kotlinx.coroutines.selects.WhileSelectKt;

public class DBHelper {
    private Context context;

    private SQLiteDatabase dbDatabase;

    public DBHelper(Context context)
    {
        this.context=context;
    }

    public DBHelper OpenDB()
    {
        DBConnector dbCon = new DBConnector(context);
        dbDatabase = dbCon.getWritableDatabase();
        return this;
    }
    public boolean CreateNewUser (UserClass userClass){
        try {
            dbDatabase.execSQL("insert into UserInfo values('" + userClass.getUserId() + "' , '" + userClass.getPassword() +  "' , '" + userClass.getUserType() + "')");
            return true;
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
            return false;

        }
    }
    public ArrayList<UserClass> ValidLogin(String UserId, String Password)//U001 123
    {
        ArrayList<UserClass> userList=new ArrayList<UserClass>();
        try {
            Cursor cursor = dbDatabase.rawQuery("Select * from UserInfo where UserID='"+
                    UserId+"'and Password='" + Password+"'", null);
            if(cursor.moveToFirst())//T
            {
                do {
                    UserClass user=new UserClass();
                    user.setUserId(cursor.getString(0));//U001
                    user.setPassword(cursor.getString(1));//123
                    user.setUserType(cursor.getString(2));//Admin
                    userList.add(user);
                } while (cursor.moveToNext());//F
            }
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
        return userList;
    }


    public boolean CreateNewCategory(CategoryClass categoryClass) {
        try
        {

            dbDatabase.execSQL("insert into CategoryTable values('"+categoryClass.getCategoryId()+ "','"+ categoryClass.getCategoryName()+"')");
            return  true;
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
            return false;
        }
    }
    public Vector<String> getCategory_Name()

    {
        Vector<String> vecCategory= new Vector<String>();
        try {
            Cursor cursor = dbDatabase.rawQuery("Select CategoryName from CategoryTable", null);
            if (cursor.moveToFirst()) ;//T
            {
                do {
                    vecCategory.add(cursor.getString(0));//Books flowers
                }
                while (cursor.moveToNext());//F


            }
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
        return vecCategory;
    }

    public String getCategory_Id(String CategoryName)
    {
        String CategoryId = null;
        try {
            Cursor cursor = dbDatabase.rawQuery("Select CategoryID from CategoryTable where CategoryName='"+CategoryName+"'",null);
            if (cursor.moveToFirst())
            {
                CategoryId=cursor.getString(0);
            }
        }
        catch (Exception ex){
            ex.printStackTrace();
        }
        return CategoryId;
    }

    public boolean InsertProduct(ProductClass productClass) {
        try {
            dbDatabase.execSQL("insert into ProductTable values('" +
                    productClass.getProductID() + "','" +
                    productClass.getProductName() +
                    "','" + productClass.getCategoryID() + "'," +
                    productClass.getPrice() + "," +
                    productClass.getQuantity() + ")");
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

        public ArrayList<ProductClass>SearchProduct(String ProductID)
        {
            ArrayList<ProductClass> productList=new ArrayList<ProductClass>();
            try{
                Cursor cursor=dbDatabase.rawQuery("Select * from ProductTable where ProductID='"+
                        ProductID+"'",null);
                if (cursor.moveToFirst())
                {
                    do {
                        ProductClass product=new ProductClass();
                        product.setProductID(cursor.getString(0));
                        product.setProductName(cursor.getString(1));
                        product.setCategoryID(cursor.getString(2));
                        product.setPrice(cursor.getInt(3));
                        product.setQuantity(cursor.getInt(4));
                        productList.add(product);

                    }
                    while (cursor.moveToNext());
                }
            }
            catch(Exception ex){
                ex.printStackTrace();
            }
            return productList;

        }

        public void BuyProduct(String ProductId,int Qty)
    {
        try {
            dbDatabase.execSQL("update ProductTable set Quantity=Quantity-"+Qty+" where ProductID='"+ProductId+"'");

    }
    catch (Exception ex)
    {
        ex.printStackTrace();
    }
    }

    public boolean InsertInvoice(InvoiceClass invoice)
    {
        try{
            dbDatabase.execSQL("insert into InvoiceTable values('"+invoice.getInvoiceId()+ "','"+ invoice.getProductId()+ "',"+ invoice.getQty()+ ","+ invoice.getTotal()+")");
            return true;

        }
        catch (Exception ex){
            ex.printStackTrace();
            return false;
        }
    }
    public Cursor SearchProduct()
    {
        Cursor cursor=null;
        try{
            cursor=dbDatabase.rawQuery("Select ProductName from ProductTable",null);
        }

        catch (Exception ex){
            ex.printStackTrace();
        }
        return cursor;
    }
    }








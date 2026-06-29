package com.rahul.bank;
import java.sql.Connection;
import java.sql.DriverManager;




public class DBconnect {
    
    static final String URL = "jdbc:mysql://localhost:3306/BANKINGPORTAL";
    static final String USERNAME = "root";
    static final String PASSWORD = "root1234";

    public static Connection getConnection() {
        Connection con = null;

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
            System.out.println("Connected to Database SucessFully ");
        }catch(Exception e){
            System.out.println("Error:"+e.getMessage());
        }
        return con;
    }



    
}

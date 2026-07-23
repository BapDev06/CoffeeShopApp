/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnt.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author HOME
 */
public class MyConnectionSingleton {
    private static MyConnectionSingleton instance; 
    private Connection conn; 
    
    private MyConnectionSingleton () {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); //Nạp Driver
            this.conn = DriverManager.getConnection ("jdbc:mysql://localhost/coffeeshopapp", "root", "123456"); 
        }catch (ClassNotFoundException | SQLException ex) {
            ex.printStackTrace();
        }
    }
    
    public static MyConnectionSingleton getInstance(){
        if(instance == null){
            instance = new MyConnectionSingleton(); 
        }
        return instance; 
    }
    
    public Connection connect() {
        return this.conn; 
    }
    
    public void close() { //Đóng kết nối
        try {
            if (conn != null && !conn.isClosed()) conn.close();
        } catch (SQLException ex){
            ex.printStackTrace();
        }
    }
}

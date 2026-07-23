/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnt.utils;
import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;

/**
 *
 * @author HOME
 */
public class MyAlert {
    private static MyAlert instance; 
    private Alert alert; 
    
    private MyAlert() { 
        this.alert = new Alert(AlertType.INFORMATION); 
    }
    
    public static MyAlert getInstance(){
        if (instance == null){
            instance = new MyAlert(); 
        }
        return instance; 
    }
    
    public Optional<ButtonType> showAlert(String content, AlertType type) {
        this.alert.setAlertType(type);
        this.alert.setContentText(content);
        return this.alert.showAndWait();
    }
}

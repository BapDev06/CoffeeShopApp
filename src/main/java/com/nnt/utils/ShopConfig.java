/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnt.utils;

/**
 *
 * @author HOME
 */
public class ShopConfig {
    private static ShopConfig instance; 
    
    private double memberDiscountRate; 
    private double vipDiscountRate; 
    private int maxTableNumber; 
    
    public static ShopConfig getInstance() {
        if (instance == null){
            instance = new ShopConfig(); 
        }
        return instance; 
    }

    /**
     * @return the memberDiscountRate
     */
    public double getMemberDiscountRate() {
        return memberDiscountRate;
    }

    /**
     * @return the vipDiscountRate
     */
    public double getVipDiscountRate() {
        return vipDiscountRate;
    }

    /**
     * @return the maxTableNumber
     */
    public int getMaxTableNumber() {
        return maxTableNumber;
    }
    
    
}

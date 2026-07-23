/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnt.services.product;

import com.nnt.pojo.Product;

/**
 *
 * @author HOME
 */
public class BaseProduct implements ProductComponent{
    private Product product;

    public BaseProduct(Product product) {
        this.product = product;
    }

    @Override
    public String getDescription() {
        return product.getName();
    }

    @Override
    public double getPrice() {
        return product.getPrice();
    }
}

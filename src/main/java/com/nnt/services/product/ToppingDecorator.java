/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnt.services.product;

import com.nnt.pojo.Topping;

/**
 *
 * @author HOME
 */
public class ToppingDecorator implements ProductComponent {
    private ProductComponent wrapped;
    private Topping topping;

    public ToppingDecorator(ProductComponent wrapped, Topping topping) {
        this.wrapped = wrapped;
        this.topping = topping;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + " + topping.getName();
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice() + topping.getPrice();
    }
}

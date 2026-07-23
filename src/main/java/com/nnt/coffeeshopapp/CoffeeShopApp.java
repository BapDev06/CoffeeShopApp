/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.nnt.coffeeshopapp;

import com.nnt.pojo.Product;
import com.nnt.pojo.Topping;
import com.nnt.services.product.BaseProduct;
import com.nnt.services.product.ProductComponent;
import com.nnt.services.product.ToppingDecorator;
import com.nnt.utils.MyConnectionSingleton;
import com.nnt.utils.themes.DarkFactory;
import com.nnt.utils.themes.HighContrastFactory;
import com.nnt.utils.themes.LightFactory;
import com.nnt.utils.themes.ThemeAbstractFactory;
import java.sql.Connection;

/**
 *
 * @author HOME
 */
public class CoffeeShopApp {

    public static void main(String[] args) {
        Connection c = MyConnectionSingleton.getInstance().connect();
        System.out.println(c != null ? "Connection successful!" : "Connection failed!");
        
        System.out.println("=== Test Abstract Factory (logic) ===");

        ThemeAbstractFactory theme1 = new LightFactory();
        System.out.println("Theme: " + theme1.getClass().getSimpleName() + " -> " + theme1.getStyleSheet());

        ThemeAbstractFactory theme2 = new DarkFactory();
        System.out.println("Theme: " + theme2.getClass().getSimpleName() + " -> " + theme2.getStyleSheet());

        ThemeAbstractFactory theme3 = new HighContrastFactory();
        System.out.println("Theme: " + theme3.getClass().getSimpleName() + " -> " + theme3.getStyleSheet());
        
        System.out.println("=== Test Decorator ===");
        Product caPheSua = new Product.Builder()
                .setId(1).setName("Ca phe sua").setPrice(25000)
                .build();
        Topping tranChau = new Topping(1, "Tran chau", 5000);
        Topping thach = new Topping(2, "Thach", 5000);

        ProductComponent order = new BaseProduct(caPheSua);
        order = new ToppingDecorator(order, tranChau);
        order = new ToppingDecorator(order, thach);

        System.out.println(order.getDescription() + ": " + order.getPrice() + "d");
    }
}

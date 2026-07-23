/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnt.pojo;

/**
 *
 * @author HOME
 */
public class Product {
    private int id; 
    private String name; 
    private double price; 
    private Category category; 
    
    private Product (Builder b){ //constructor
        this.id = b.id;
        this.name = b.name;
        this.price = b.price;
        this.category = b.category;
    }
    
    public static class Builder{
        private int id; 
        private String name; 
        private double price; 
        private Category category; 
        
        
        public Builder setId(int id){
            this.id = id; 
            return this; 
        }
        
        public Builder setName(String name){
            this.name = name; 
            return this; 
        }
        
        public Builder setPrice(double price){
            this.price = price; 
            return this; 
        }
        
        public Builder setCategory(Category category){
            this.category = category; 
            return this; 
        }
        
        public Product build(){
            return new Product(this); 
        }
        
    }

    /**
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the price
     */
    public double getPrice() {
        return price;
    }

    /**
     * @param price the price to set
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * @return the category
     */
    public Category getCategory() {
        return category;
    }

    /**
     * @param category the category to set
     */
    public void setCategory(Category category) {
        this.category = category;
    }
    
    
}

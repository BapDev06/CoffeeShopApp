/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnt.pojo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author HOME
 */

/*•	Dùng Builder để dựng đối tượng Order 
(nhiều trường: tableNumber, customerType, danh sách OrderItem, orderDate, total).*/

public class Order {
    private int id; 
    private int tableNumber; 
    private String customerType; 
    private List<OrderItem> items = new ArrayList<>(); 
    private LocalDateTime orderDate; 
    private double total; 
    
    private Order(Builder b){
        this.id = b.id; 
        this.tableNumber = b.tableNumber; 
        this.customerType = b.customerType; 
        this.items = b.items; 
        this.orderDate = b.orderDate; 
        this.total = b.total; 
    }
    
    public static class Builder {
        private int id; 
        private int tableNumber; 
        private String customerType; 
        private List<OrderItem> items = new ArrayList<>(); 
        private LocalDateTime orderDate; 
        private double total; 
        
        public Builder setID(int id){
            this.id = id; 
            return this; 
        }
        
        public Builder setTableNumber(int tableNumber) { 
            this.tableNumber = tableNumber; 
            return this; 
        }
        public Builder setCustomerType(String customerType) {   
            this.customerType = customerType; 
            return this; 
        }
        public Builder setOrderDate(LocalDateTime orderDate) {  
            this.orderDate = orderDate; 
            return this; 
        }
        public Builder setTotal(double total) { 
            this.total = total; 
            return this; 
        }
        
        public Builder addItem(OrderItem item) {
            this.items.add(item);
        return this;
        }

        public Order build() {
            return new Order(this);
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
     * @return the tableNumber
     */
    public int getTableNumber() {
        return tableNumber;
    }

    /**
     * @param tableNumber the tableNumber to set
     */
    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    /**
     * @return the customerType
     */
    public String getCustomerType() {
        return customerType;
    }

    /**
     * @param customerType the customerType to set
     */
    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    /**
     * @return the items
     */
    public List<OrderItem> getItems() {
        return items;
    }

    /**
     * @param items the items to set
     */
    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    /**
     * @return the orderDate
     */
    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    /**
     * @param orderDate the orderDate to set
     */
    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    /**
     * @return the total
     */
    public double getTotal() {
        return total;
    }

    /**
     * @param total the total to set
     */
    public void setTotal(double total) {
        this.total = total;
    }
    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tuan_10;

/**
 *
 * @author Alxer
 */
public abstract class Shape {
    private String color;
    
    public Shape(String color)
    {
        this.color = color;
    }
    
    public abstract double getArea();
    
    
    public void xuat()
    {
        System.out.println("Mau: " + color);
    }
}

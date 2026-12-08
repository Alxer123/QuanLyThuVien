/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tuan_10;

/**
 *
 * @author Alxer
 */
public class Rectangle extends Shape {
    private int length;
    private int width;
    
    public Rectangle(String color, int length, int width) {
        super(color);
        this.length = length;
        this.width = width;
    }
    
    @Override
    public double getArea()
    {
        return length * width;
    }
    
    
    public void xuat()
    {
        super.xuat();
        System.out.println("Chieu dai: " + length);
        System.out.println("Chieu rong: " + width);
    }
    
}

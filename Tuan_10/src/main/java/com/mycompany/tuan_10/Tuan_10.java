/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tuan_10;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Alxer
 */
public class Tuan_10 {

    public static void main(String[] args) {
        static ArrayList<Shape> list = new ArrayList<>();
        
        public void addShape(Shape s)
        {
            list.add(s);
        }
        
        public void displayAll()
        {
            if (list.isEmpty()) {
                System.out.println("Danh sách hình học đang trống.");
                return;
            }
            System.out.println("=== DANH SÁCH CÁC HÌNH HỌC ===");
            for (Shape s : list)
            {
                System.out.println(s.toString() + " -> Diện tích: " + s.getArea());
            }
        }
        
        public double calculateTotalArea() {
            double totalArea = 0;
            for (Shape s : list) {
                totalArea += s.getArea();
            }
            return totalArea;
        }
        
        
        Shape hinhVuong = new Rectangle("Red", 10, 15);
        Shape tamGiac = new Triangle("Yellow", 4, 5);
        
        
        double areaRec = hinhVuong.getArea();
        double areaTri = tamGiac.getArea();
        
        System.out.println("Dien tich hinh vuong la: " + areaRec);
        System.out.println("Dien tich tam giac la: " + areaTri);
        
        hinhVuong.xuat();
        tamGiac.xuat();
    }
}

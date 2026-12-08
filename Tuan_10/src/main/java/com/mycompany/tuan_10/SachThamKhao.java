/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tuan_10;

import java.util.Scanner;

/**
 *
 * @author Alxer
 */
public class SachThamKhao extends Sach {
    private double thue;
    
    public SachThamKhao() {}
    
    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue)
    {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }
    
    @Override
    public double tinhThanhTien()
    {
        return soLuong * donGia + thue;
    }
    
   @Override
   public void nhap(Scanner sc)
   {
       super.nhap(sc);
       System.out.print("Nhap thue: ");
       thue = sc.nextDouble();
   }
}

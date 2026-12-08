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
public class SachGiaoKhoa extends Sach {
    private String tinhTrang;
    
    public SachGiaoKhoa() {}
    
    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang)
    {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }
    
    @Override
    public double tinhThanhTien()
    {
        if (tinhTrang.equalsIgnoreCase("Moi"))
        {
            return soLuong * donGia;
        }
        else
        {
            return 0.5 * soLuong * donGia;
        }
    }
    
    @Override
    public void nhap(Scanner sc)
    {
        super.nhap(sc);
        System.out.print("Nhap tinh trang: ");
        tinhTrang = sc.nextLine();
    }
}

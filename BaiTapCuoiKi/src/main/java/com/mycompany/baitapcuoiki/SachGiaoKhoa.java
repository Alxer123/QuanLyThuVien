/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baitapcuoiki;

import java.util.Scanner;

public class SachGiaoKhoa extends Sach {

    private String tinhTrang;

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
            double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        String s = kiemTraString(tinhTrang, "Tinh trang");
        if (!s.equalsIgnoreCase("Moi") && !s.equalsIgnoreCase("Cu")) {
            throw new IllegalArgumentException("Tinh trang phai nhap 'Moi' hoac 'Cu'");
        }
        this.tinhTrang = s.equalsIgnoreCase("Moi") ? "Moi" : "Cu";
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap tinh trang (Moi / Cu): ");
        setTinhTrang(sc.nextLine());
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Tinh trang: " + tinhTrang);
    }

    @Override
    public double tinhThanhTien() {
        if ("Moi".equalsIgnoreCase(tinhTrang)) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toFileString() {
        return "SGK|" + getMaSach() + "|" + getTenSach() + "|" + getNhaXuatBan() + "|"
                + getNamXuatBan() + "|" + getDonGia() + "|" + getSoLuong() + "|" + getTinhTrang();
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString() + String.format("| Tinh Trang: %s | Thanh Tien: %,.3f", tinhTrang, tinhThanhTien());
    }
}

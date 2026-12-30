/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baitapcuoiki;

import java.util.Scanner;

public class SachThamKhao extends Sach {

    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
            double donGia, int soLuong, double thue) {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (!Double.isFinite(thue) || thue < 0) {
            throw new IllegalArgumentException("Thue khong duoc am");
        }
        this.thue = thue;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap thue: ");
        setThue(Double.parseDouble(sc.nextLine().trim()));
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf("Thue: %,.3f%n", thue);
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toFileString() {
        return "STK|" + getMaSach() + "|" + getTenSach() + "|" + getNhaXuatBan() + "|"
                + getNamXuatBan() + "|" + getDonGia() + "|" + getSoLuong() + "|" + getThue();
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString() + String.format("| Thue: %,.3f | Thanh Tien: %,.3f", thue, tinhThanhTien());
    }
}

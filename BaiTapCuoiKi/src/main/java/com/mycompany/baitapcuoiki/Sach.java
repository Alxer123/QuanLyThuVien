/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baitapcuoiki;

import java.time.Year;
import java.util.Scanner;

public abstract class Sach implements ITinhTien {

    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private int namXuatBan;
    private double donGia;
    private int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String nhaXuatBan, int namXuatBan, double donGia, int soLuong) {
        setMaSach(maSach);
        setTenSach(tenSach);
        setNhaXuatBan(nhaXuatBan);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    public String kiemTraString(String value, String tenBien) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(tenBien + " khong duoc de trong");
        }
        String trimmed = value.trim();
        if (trimmed.contains("|")) {
            throw new IllegalArgumentException(tenBien + " khong duoc chua ky tu '|'");
        }
        return trimmed;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = kiemTraString(maSach, "Ma sach");
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = kiemTraString(tenSach, "Ten sach");
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = kiemTraString(nhaXuatBan, "Nha xuat ban");
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Year.now().getValue();
        if (namXuatBan < 1900 || namXuatBan > namHienTai) {
            throw new IllegalArgumentException("Nam xuat ban phai nam trong khoang 1900 - " + namHienTai);
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (!Double.isFinite(donGia) || donGia <= 0) {
            throw new IllegalArgumentException("Don gia phai lon hon 0");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0");
        }
        this.soLuong = soLuong;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        setMaSach(sc.nextLine());
        System.out.print("Nhap ten sach: ");
        setTenSach(sc.nextLine());
        System.out.print("Nhap nha xuat ban: ");
        setNhaXuatBan(sc.nextLine());
        System.out.print("Nhap nam xuat ban: ");
        setNamXuatBan(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Nhap don gia: ");
        setDonGia(Double.parseDouble(sc.nextLine().trim()));
        System.out.print("Nhap so luong: ");
        setSoLuong(Integer.parseInt(sc.nextLine().trim()));
    }

    public void xuat() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ten sach: " + tenSach);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
        System.out.println("Nam xuat ban: " + namXuatBan);
        System.out.printf("Don gia: %,.3f%n", donGia);
        System.out.println("So luong: " + soLuong);
    }

    @Override
    public abstract double tinhThanhTien();

    public abstract String toFileString();

    @Override
    public String toString() {
        return String.format("Ma sach: %s | Ten sach: %s | Nha xuat ban: %s | Nam xuat ban: %d | Don gia: %,.3f | So luong: %d ",
                maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong);
    }
}

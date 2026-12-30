/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baitapcuoiki;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DSSach {

    private ArrayList<Sach> ds;

    public DSSach() {
        this.ds = new ArrayList<>();
    }

    public DSSach(ArrayList<Sach> ds) {
        this.ds = (ds != null) ? ds : new ArrayList<>();
    }

    public void themSach(Sach s) {
        if (s == null) {
            throw new IllegalArgumentException("Sach khong duoc null");
        }
        if (daTonTai(s.getMaSach())) {
            throw new IllegalArgumentException("Ma sach '" + s.getMaSach() + "' da ton tai");
        }
        ds.add(s);
    }

    public int timViTriTheoMa(String maSach) {
        if (maSach == null || maSach.trim().isEmpty()) {
            return -1;
        }
        String ma = maSach.trim();
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getMaSach().equalsIgnoreCase(ma)) {
                return i;
            }
        }
        return -1;
    }

    public Sach timSachTheoMa(String maSach) throws KhongTimThaySachException {
        int viTri = timViTriTheoMa(maSach);
        if (viTri == -1) {
            throw new KhongTimThaySachException("Khong tim thay sach co ma: " + maSach);
        }
        return ds.get(viTri);
    }

    public boolean daTonTai(String maSach) {
        return timViTriTheoMa(maSach) != -1;
    }

    public void suaSach(String maSach, Sach sachMoi) throws KhongTimThaySachException {
        if (sachMoi == null) {
            throw new IllegalArgumentException("Sach moi khong duoc null");
        }
        int viTri = timViTriTheoMa(maSach);
        if (viTri == -1) {
            throw new KhongTimThaySachException("Khong tim thay sach co ma: " + maSach);
        }
        if (!sachMoi.getMaSach().equalsIgnoreCase(maSach.trim()) && daTonTai(sachMoi.getMaSach())) {
            throw new IllegalArgumentException("Ma sach '" + sachMoi.getMaSach() + "' da ton tai");
        }
        ds.set(viTri, sachMoi);
    }

    public void xoaSach(String maSach) throws KhongTimThaySachException {
        Sach s = timSachTheoMa(maSach);
        ds.remove(s);
    }

    public double tinhTongSGK() {
        double tong = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongSTK() {
        double tong = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongTien() {
        double tong = 0;
        for (Sach s : ds) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double tbDonGiaSTK() {
        int count = 0;
        double tong = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                count++;
            }
        }
        if (count == 0) {
            throw new ArithmeticException("Chua co sach tham khao de tinh trung binh don gia");
        }
        return tong / count;
    }

    public void hienThi() {
        hienThi(ds);
    }

    public void hienThi(ArrayList<Sach> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("Danh sach trong.");
            return;
        }
        for (Sach s : list) {
            System.out.println(s);
        }
    }

    public ArrayList<Sach> xuatSGKTheoNXB(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten nha xuat ban khong duoc de trong!");
        }
        String nxb = nhaXuatBan.trim();
        ArrayList<Sach> result = new ArrayList<>();
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                result.add(s);
            }
        }
        return result;
    }

    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : ds) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    public void docFile(String tenFile) throws IOException {
        int lineCount = 0;
        int successCount = 0;
        int errorCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String line;

            while ((line = br.readLine()) != null) {
                lineCount++;
                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    String[] parts = line.split("\\|", -1);
                    if (parts.length != 8) {
                        throw new IllegalArgumentException(
                                "Sai so luong truong (can 8, thuc te " + parts.length + ")");
                    }

                    String loaiSach = parts[0].trim().toUpperCase();
                    String maSach = parts[1].trim();
                    String tenSach = parts[2].trim();
                    String nhaXuatBan = parts[3].trim();
                    int namXuatBan = Integer.parseInt(parts[4].trim());
                    double donGia = Double.parseDouble(parts[5].trim());
                    int soLuong = Integer.parseInt(parts[6].trim());

                    Sach s;
                    if (loaiSach.equals("SGK")) {
                        s = new SachGiaoKhoa(maSach, tenSach, nhaXuatBan, namXuatBan,
                                donGia, soLuong, parts[7].trim());
                    } else if (loaiSach.equals("STK")) {
                        double thue = Double.parseDouble(parts[7].trim());
                        s = new SachThamKhao(maSach, tenSach, nhaXuatBan, namXuatBan,
                                donGia, soLuong, thue);
                    } else {
                        throw new IllegalArgumentException("Loai sach khong hop le: " + loaiSach);
                    }

                    themSach(s);
                    successCount++;
                } catch (IllegalArgumentException e) {
                    errorCount++;
                    String chiTiet = (e instanceof NumberFormatException)
                            ? "Sai dinh dang so (" + e.getMessage() + ")"
                            : e.getMessage();
                    System.out.println("Dong " + lineCount + " khong hop le -> bo qua: " + chiTiet);
                }
            }
        }

        System.out.println("Da hoan thanh doc file | Hop le: " + successCount + " | Loi: " + errorCount);
    }
}

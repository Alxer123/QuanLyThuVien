/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.baitapcuoiki;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class BaiTapCuoiKi {

    private static final Scanner sc = new Scanner(System.in);
    private static final String tenFile = "SACH.TXT";

    private static String nhapChuoi(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static String nhapChuoiHopLe(String prompt, String tenTruong) {
        String s = nhapChuoi(prompt);
        if (s.isEmpty()) {
            throw new IllegalArgumentException(tenTruong + " khong duoc de trong!");
        }
        if (s.contains("|")) {
            throw new IllegalArgumentException(tenTruong + " khong duoc chua ky tu '|'!");
        }
        return s;
    }

    private static int nhapSoNguyen(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen hop le!");
            }
        }
    }

    private static double nhapSoThuc(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so thuc hop le!");
            }
        }
    }

    private static void menu() {
        System.out.println("==================== QUAN LY THU VIEN ====================");
        System.out.println("1.  Them sach moi (Sach Giao Khoa / Sach Tham Khao)");
        System.out.println("2.  Sua sach theo ma sach");
        System.out.println("3.  Xoa sach theo ma sach");
        System.out.println("4.  Tim sach theo ma");
        System.out.println("5.  Hien thi danh sach sach");
        System.out.println("6.  Thong ke tong tien & TB don gia STK");
        System.out.println("7.  Xuat sach giao khoa theo NXB");
        System.out.println("8.  Ghi du lieu vao file " + tenFile);
        System.out.println("9.  Doc du lieu tu file " + tenFile);
        System.out.println("10. Nap du lieu mau (test nhanh)");
        System.out.println("0.  Thoat");
        System.out.println("==========================================================");
    }

    private static Sach taoSach(String ma, int loai) {
        String ten = nhapChuoiHopLe("Nhap ten sach: ", "Ten sach");
        String nxb = nhapChuoiHopLe("Nhap nha xuat ban: ", "Nha xuat ban");
        int namXuatBan = nhapSoNguyen("Nhap nam xuat ban: ");
        double donGia = nhapSoThuc("Nhap don gia: ");
        int soLuong = nhapSoNguyen("Nhap so luong: ");

        if (loai == 1) {
            String tinhTrang = nhapChuoiHopLe("Nhap tinh trang (Moi/Cu): ", "Tinh trang");
            return new SachGiaoKhoa(ma, ten, nxb, namXuatBan, donGia, soLuong, tinhTrang);
        }
        double thue = nhapSoThuc("Nhap tien thue: ");
        return new SachThamKhao(ma, ten, nxb, namXuatBan, donGia, soLuong, thue);
    }

    private static void themSach(DSSach ds) {
        System.out.println("1. Sach giao khoa (SGK) | 2. Sach tham khao (STK)");
        int loai = nhapSoNguyen("Chon loai sach: ");
        if (loai != 1 && loai != 2) {
            throw new IllegalArgumentException("Loai sach chi duoc chon 1 hoac 2!");
        }

        String ma = nhapChuoiHopLe("Nhap ma sach: ", "Ma sach");
        if (ds.daTonTai(ma)) {
            throw new IllegalArgumentException("Ma sach '" + ma + "' da ton tai!");
        }

        ds.themSach(taoSach(ma, loai));
        System.out.println("Them sach thanh cong!");
    }

    private static void suaSach(DSSach ds) throws KhongTimThaySachException {
        String ma = nhapChuoi("Nhap ma sach can sua: ");
        Sach cu = ds.timSachTheoMa(ma);
        System.out.println("Thong tin hien tai: " + cu);

        int loai = (cu instanceof SachGiaoKhoa) ? 1 : 2;
        Sach moi = taoSach(cu.getMaSach(), loai);
        ds.suaSach(cu.getMaSach(), moi);
        System.out.println("Cap nhat thong tin sach thanh cong!");
    }

    private static void xoaSach(DSSach ds) throws KhongTimThaySachException {
        String ma = nhapChuoi("Nhap ma sach can xoa: ");
        ds.xoaSach(ma);
        System.out.println("Xoa sach thanh cong!");
    }

    private static void timTheoMa(DSSach ds) throws KhongTimThaySachException {
        String ma = nhapChuoi("Nhap ma sach can tim: ");
        Sach s = ds.timSachTheoMa(ma);
        System.out.println("Ket qua tim kiem:");
        System.out.println(s);
    }

    private static void thongKe(DSSach ds) {
        System.out.println("===== THONG KE =====");
        System.out.printf("Tong tien SGK      : %,.3f%n", ds.tinhTongSGK());
        System.out.printf("Tong tien STK      : %,.3f%n", ds.tinhTongSTK());
        System.out.printf("Tong tien tat ca   : %,.3f%n", ds.tinhTongTien());
        try {
            System.out.printf("TB don gia STK     : %,.3f%n", ds.tbDonGiaSTK());
        } catch (ArithmeticException e) {
            System.out.println("TB don gia STK     : " + e.getMessage());
        }
    }

    private static void xuatSGKTheoNXB(DSSach ds) {
        String nxb = nhapChuoiHopLe("Nhap ten nha xuat ban: ", "Nha xuat ban");
        ArrayList<Sach> kq = ds.xuatSGKTheoNXB(nxb);
        if (kq.isEmpty()) {
            System.out.println("Khong tim thay sach giao khoa cua NXB '" + nxb + "'.");
            return;
        }
        System.out.println("Danh sach sach giao khoa cua NXB '" + nxb + "':");
        ds.hienThi(kq);
    }

    private static void napDuLieuMau(DSSach ds) {
        int daThem = 0;
        try {
            Sach[] mau = {
                new SachGiaoKhoa("SGK01", "Toan 12", "NXB Giao Duc", 2024, 25000, 15, "Moi"),
                new SachGiaoKhoa("SGK02", "Ngu Van 11", "NXB Giao Duc", 2023, 22000, 10, "Cu"),
                new SachThamKhao("STK01", "Lap trinh Java", "NXB Lao Dong", 2025, 95000, 8, 12000),
                new SachThamKhao("STK02", "Cau truc du lieu", "NXB KHKT", 2022, 110000, 5, 15000)
            };
            for (Sach s : mau) {
                try {
                    ds.themSach(s);
                    daThem++;
                } catch (IllegalArgumentException e) {
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Loi du lieu mau: " + e.getMessage());
        }
        System.out.println("Da nap " + daThem + " sach mau.");
    }

    public static void main(String[] args) {
        DSSach ds = new DSSach();
        int chon;

        do {
            menu();
            chon = nhapSoNguyen("Chon chuc nang: ");
            System.out.println();

            try {
                switch (chon) {
                    case 1:
                        themSach(ds);
                        break;
                    case 2:
                        suaSach(ds);
                        break;
                    case 3:
                        xoaSach(ds);
                        break;
                    case 4:
                        timTheoMa(ds);
                        break;
                    case 5:
                        System.out.println("===== DANH SACH SACH =====");
                        ds.hienThi();
                        break;
                    case 6:
                        thongKe(ds);
                        break;
                    case 7:
                        xuatSGKTheoNXB(ds);
                        break;
                    case 8:
                        ds.ghiFile(tenFile);
                        System.out.println("Da ghi du lieu vao file " + tenFile + " thanh cong!");
                        break;
                    case 9:
                        ds.docFile(tenFile);
                        break;
                    case 10:
                        napDuLieuMau(ds);
                        break;
                    case 0:
                        System.out.println("Da thoat chuong trinh.");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le! Vui long chon tu 0 den 10.");
                }
            } catch (KhongTimThaySachException | IllegalArgumentException | ArithmeticException e) {
                System.out.println("Loi: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi doc/ghi file: " + e.getMessage());
            }

            System.out.println();
        } while (chon != 0);

        sc.close();
    }
}

package com.mycompany.tuan_10;

import java.util.ArrayList;
import java.util.Scanner;

public class Tuan_10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> dsSach = new ArrayList<>();

        // Thêm dữ liệu mẫu vào danh sách sách của thư viện
        // SachGiaoKhoa(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, tinhTrang)
        dsSach.add(new SachGiaoKhoa("001", "12-10-2025", 20000, 10, "NXB Giao Duc", "Moi"));
        dsSach.add(new SachGiaoKhoa("002", "15-10-2025", 20000, 5, "NXB Giao Duc", "Cu"));

        // SachThamKhao(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, thue)
        dsSach.add(new SachThamKhao("003", "20-10-2025", 50000, 4, "NXB Tre", 15000));

        // Tính tổng tiền của tất cả các cuốn sách trong thư viện
        double tongTien = 0;
        for (Sach s : dsSach) {
            tongTien += s.tinhThanhTien();
        }

        System.out.printf("Tong tien tat ca cac cuon sach trong thu vien: %,.0f VND\n", tongTien);
    }
}
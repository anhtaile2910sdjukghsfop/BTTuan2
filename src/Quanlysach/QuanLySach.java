/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Quanlysach;

/**
 *
 * @author Admin
 */


import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhSach = new ArrayList<>();

        System.out.print("Nhập số lượng sách: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\nNhập sách thứ " + (i + 1) + ":");
            System.out.print("Chọn loại sách (1. Giáo khoa / 2. Tham khảo): ");
            int loai = Integer.parseInt(sc.nextLine());

            System.out.print("Mã sách: ");
            String ma = sc.nextLine();
            System.out.print("Tên sách: ");
            String ten = sc.nextLine();
            System.out.print("Đơn giá: ");
            double gia = Double.parseDouble(sc.nextLine());

            if (loai == 1) {
                System.out.print("Tình trạng (mới/cũ): ");
                String tinhTrang = sc.nextLine();
                System.out.print("Số lượng: ");
                int soLuong = Integer.parseInt(sc.nextLine());
                danhSach.add(new SachGiaoKhoa(ma, ten, gia, tinhTrang, soLuong));
            } else if (loai == 2) {
                System.out.print("Thuế: ");
                double thue = Double.parseDouble(sc.nextLine());
                System.out.print("Số lượng: ");
                int soLuong = Integer.parseInt(sc.nextLine());
                danhSach.add(new SachThamKhao(ma, ten, gia, thue, soLuong));
            } else {
                System.out.println("Loại không hợp lệ.");
            }
        }

        System.out.println("\n=== DANH SÁCH SÁCH ===");
        for (Sach s : danhSach) {
            System.out.println(s);
        }

        sc.close();
    }
}
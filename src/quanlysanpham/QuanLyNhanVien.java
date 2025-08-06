/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quanlysanpham;



import java.util.*;
/**
 *
 * @author Admin
 */
public class QuanLyNhanVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<NhanVien> ds = new ArrayList<>();

        System.out.print("Nhập số lượng nhân viên: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("Nhân viên thứ " + (i + 1));
            System.out.print("Loại (1 - Văn phòng, 2 - Sản xuất): ");
            int loai = Integer.parseInt(sc.nextLine());

            System.out.print("Họ tên: ");
            String hoTen = sc.nextLine();
            System.out.print("Lương cơ bản: ");
            double luongCoBan = Double.parseDouble(sc.nextLine());

            if (loai == 1) {
                System.out.print("Số ngày làm việc: ");
                int soNgay = Integer.parseInt(sc.nextLine());
                ds.add(new NhanVienVanPhong(hoTen, luongCoBan, soNgay));
            } else {
                System.out.print("Số sản phẩm: ");
                int soSP = Integer.parseInt(sc.nextLine());
                ds.add(new NhanVienSanXuat(hoTen, luongCoBan, soSP));
            }
        }

        System.out.println("\n--- Thông tin nhân viên ---");
        for (NhanVien nv : ds) {
            nv.hienThiThongTin();
            System.out.println("------");
        }
    }
}
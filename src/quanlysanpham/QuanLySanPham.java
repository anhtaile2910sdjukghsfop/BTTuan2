/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quanlysanpham;

import java.util.*;

/**
 *
 * @author Admin
 */
public class QuanLySanPham {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<SanPham> ds = new ArrayList<>();

        System.out.print("Nhập số sản phẩm: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("Nhập sản phẩm thứ " + (i + 1));
            System.out.print("Mã: ");
            String ma = sc.nextLine();
            System.out.print("Tên: ");
            String ten = sc.nextLine();
            System.out.print("Giá: ");
            double gia = Double.parseDouble(sc.nextLine());
            ds.add(new SanPham(ma, ten, gia));
        }

        // Sắp xếp giảm dần theo giá
        ds.sort((a, b) -> Double.compare(b.getGia(), a.getGia()));

        System.out.println("\n--- Danh sách sau khi sắp xếp giảm dần theo giá ---");
        for (SanPham sp : ds) {
            System.out.println(sp);
        }

        // Tìm sản phẩm có giá cao nhất
        SanPham max = ds.get(0);
        for (SanPham sp : ds) {
            if (sp.getGia() > max.getGia()) {
                max = sp;
            }
        }

        System.out.println("\n--- Sản phẩm có giá cao nhất ---");
        System.out.println(max);
    }
}
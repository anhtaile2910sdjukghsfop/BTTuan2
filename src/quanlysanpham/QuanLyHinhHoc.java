/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quanlysanpham;

/**
 *
 * @author Admin
 */
import java.util.*;

public class QuanLyHinhHoc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<IHinhHoc> danhSach = new ArrayList<>();

        System.out.print("Nhập số lượng hình tròn: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập bán kính hình tròn thứ " + (i + 1) + ": ");
            double r = Double.parseDouble(sc.nextLine());
            danhSach.add(new HinhTron(r));
        }

        System.out.println("\nDanh sách các hình tròn:");
        for (IHinhHoc h : danhSach) {
            System.out.println(h.toString());
        }
    }
}

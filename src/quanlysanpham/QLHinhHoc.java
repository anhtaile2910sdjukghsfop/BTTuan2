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

public class QLHinhHoc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<IHinhHoc> danhSach = new ArrayList<>();

        System.out.print("Nhập số lượng hình tròn: ");
        int soHinhTron = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < soHinhTron; i++) {
            System.out.print("Bán kính hình tròn thứ " + (i + 1) + ": ");
            double r = Double.parseDouble(sc.nextLine());
            danhSach.add(new HinhTron(r));
        }

        System.out.print("Nhập số lượng hình chữ nhật: ");
        int soHinhCN = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < soHinhCN; i++) {
            System.out.print("Chiều dài hình chữ nhật thứ " + (i + 1) + ": ");
            double dai = Double.parseDouble(sc.nextLine());
            System.out.print("Chiều rộng: ");
            double rong = Double.parseDouble(sc.nextLine());
            danhSach.add(new HinhChuNhat(dai, rong));
        }

        System.out.println("\n=== DANH SÁCH HÌNH HỌC ===");
        for (IHinhHoc h : danhSach) {
            System.out.println(h.toString());
        }
    }
}
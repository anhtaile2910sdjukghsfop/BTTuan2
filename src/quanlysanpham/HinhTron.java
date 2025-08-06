/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quanlysanpham;

/**
 *
 * @author Admin
 */
public class HinhTron implements IHinhHoc {
    private double banKinh;

    public HinhTron(double banKinh) {
        this.banKinh = banKinh; 
    }

    @Override
    public double tinhDienTich() {
        return Math.PI * banKinh * banKinh;
    }

    @Override
    public String toString() {
        return "Hình tròn có bán kính = " + banKinh + ", diện tích = " + String.format("%.2f", tinhDienTich());
    }
}
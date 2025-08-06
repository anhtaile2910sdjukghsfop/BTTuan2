/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quanlysanpham;


/**
 *
 * @author Admin
 */
public class SanPham {
    private String ma;
    private String ten;
    private double gia;

    public SanPham(String ma, String ten, double gia) {
        this.ma = ma;
        this.ten = ten;
        this.gia = gia;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public double getGia() {
        return gia;
    }

    @Override
    public String toString() {
        return "Mã: " + ma + ", Tên: " + ten + ", Giá: " + gia;
    }
}
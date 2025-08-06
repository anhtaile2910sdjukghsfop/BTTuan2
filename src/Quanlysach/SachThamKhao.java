/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Quanlysach;

/**
 *
 * @author Admin
 */
public class SachThamKhao extends Sach {
    private double thue;
    private int soLuong;

    public SachThamKhao(String maSach, String tenSach, double donGia, double thue, int soLuong) {
        super(maSach, tenSach, donGia);
        this.thue = thue;
        this.soLuong = soLuong;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    @Override
    public double thanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public String toString() {
        return super.toString() + ", Thuế: " + thue + ", Số lượng: " + soLuong + ", Thành tiền: " + thanhTien();
    }
}
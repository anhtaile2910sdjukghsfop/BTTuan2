/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Quanlysach;

/**
 *
 * @author Admin
 */
public abstract class Sach {
    protected String maSach;
    protected String tenSach;
    protected double donGia;

    public Sach(String maSach, String tenSach, double donGia) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.donGia = donGia;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public abstract double thanhTien();

    @Override
    public String toString() {
        return "Mã sách: " + maSach + ", Tên sách: " + tenSach + ", Đơn giá: " + donGia;
    }
}
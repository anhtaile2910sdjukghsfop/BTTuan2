/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Quanlysach;

/**
 *
 * @author Admin
 */
public class SachGiaoKhoa extends Sach {
    private boolean tinhTrang;
    private int soLuong;

    public SachGiaoKhoa(String maSach, String tenSach, double donGia, boolean tinhTrang, int soLuong) {
        super(maSach, tenSach, donGia);
        this.tinhTrang = tinhTrang;
        this.soLuong = soLuong;
    }

    public boolean isTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(boolean tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    @Override
    public double thanhTien() {
        if (tinhTrang) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }

    @Override
    public String toString() {
        String tinhTrangStr = tinhTrang ? "Mới" : "Cũ";
        return super.toString() + ", Tình trạng: " + tinhTrangStr + ", Số lượng: " + soLuong + ", Thành tiền: " + thanhTien();
    }
}
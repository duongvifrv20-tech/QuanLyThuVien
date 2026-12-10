/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baithuchanhtuan10;
import java.util.Scanner;
public abstract class Sach implements IThanhtien {
    public String maSach;
    public int ngay;
    public int thang;
    public int nam;
    public double donGia;
    public int soLuong;
    public String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, int ngay, int thang, int nam, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngay = ngay;
        this.thang = thang;
        this.nam = nam;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public void NhapThongTinSach(Scanner sc) {
        System.out.print("Mã sách: ");
        maSach = sc.next();
        System.out.print("Ngày nhập: ");
        ngay = sc.nextInt();
        System.out.print("Tháng nhập: ");
        thang = sc.nextInt();
        System.out.print("Năm nhập: ");
        nam = sc.nextInt();
        System.out.print("Đơn giá: ");
        donGia = sc.nextDouble();
        System.out.print("Số lượng: ");
        soLuong = sc.nextInt();
        System.out.print("Nhà xuất bản: ");
        nhaXuatBan = sc.next();
    }

    // Không cài đặt tinhThanhTien() ở đây, để lớp con tự định nghĩa

    public void InThongTinSach() {
        System.out.println("Mã sách : " + maSach);
        System.out.println("Ngày nhập : " + ngay + "/" + thang + "/" + nam);
        System.out.println("Đơn giá : " + donGia);
        System.out.println("Số lượng : " + soLuong);
        System.out.println("Nhà xuất bản : " + nhaXuatBan);
    }
}
    

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bài.thực.hành.tuần.pkg10;
import java.util.ArrayList;
import java.util.Scanner;
public class BàiThựcHànhTuần10 {

    // Nhập danh sách sách
    static void nhapDanhSach(ArrayList<Sach> ds, Scanner sc) {
        System.out.print("Nhập số lượng sách: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.println("--- Sách thứ " + i + " ---");
            System.out.print("Loại sách (1. Giáo khoa, 2. Tham khảo): ");
            int loai = sc.nextInt();
            Sach s;
            if (loai == 1) {
                s = new SachGiaoKhoa();
            } else if (loai == 2) {
                s = new SachThamKhao();
            } else {
                System.out.println("Loại sách không hợp lệ, nhập lại!");
                i--;
                continue;
            }
            s.NhapThongTinSach(sc);
            ds.add(s);
        }
    }

    // Xuất danh sách sách
    static void xuatDanhSach(ArrayList<Sach> ds) {
        System.out.println("=== Danh sách " + ds.size() + " cuốn sách ===");
        for (Sach s : ds) {
            s.InThongTinSach();
        }
    }

    // Tính tổng tiền của tất cả các cuốn sách trong thư viện
    static double tongTienTatCa(ArrayList<Sach> ds) {
        double tong = 0;
        for (Sach s : ds) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhSach = new ArrayList<>();

        nhapDanhSach(danhSach, sc);
        xuatDanhSach(danhSach);

        System.out.println("Tổng tiền của tất cả sách trong thư viện: " + tongTienTatCa(danhSach));
    }
}


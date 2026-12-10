/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package baithuchanhtuan10;

import java.util.Scanner;

public class BaiThucHanhTuan10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach dsSach = new DSSach();
        int chon;

        do {
            System.out.println("\n===== QUẢN LÝ SÁCH =====");
            System.out.println("1. Thêm sách");
            System.out.println("2. Xoá sách");
            System.out.println("3. Cập nhật sách");
            System.out.println("4. Xuất danh sách");
            System.out.println("5. Thống kê theo loại sách");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            chon = sc.nextInt();

            switch (chon) {
                case 1: dsSach.them(sc); break;
                case 2: dsSach.xoa(sc); break;
                case 3: dsSach.capNhat(sc); break;
                case 4: dsSach.xuat(); break;
                case 5: dsSach.thongKe(); break;
                case 0: System.out.println("Thoát chương trình."); break;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 0);
    }
}
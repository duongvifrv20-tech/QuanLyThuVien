/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baithuchanhtuan10;

import java.util.ArrayList;
import java.util.Scanner;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    // Tìm vị trí sách theo mã, không có trả về -1
    private int timViTri(String ma) {
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).maSach.equalsIgnoreCase(ma)) {
                return i;
            }
        }
        return -1;
    }

    // Thêm mới
    public void them(Scanner sc) {
        System.out.print("Loại sách (1. Giáo khoa, 2. Tham khảo): ");
        int loai = sc.nextInt();
        Sach s;
        if (loai == 1) {
            s = new SachGiaoKhoa();
        } else if (loai == 2) {
            s = new SachThamKhao();
        } else {
            System.out.println("Loại sách không hợp lệ!");
            return;
        }
        s.NhapThongTinSach(sc);
        if (timViTri(s.maSach) >= 0) {
            System.out.println("Mã sách đã tồn tại, không thêm!");
            return;
        }
        ds.add(s);
        System.out.println("Đã thêm sách.");
    }

    // Xoá theo mã
    public void xoa(Scanner sc) {
        System.out.print("Nhập mã sách cần xoá: ");
        int vt = timViTri(sc.next());
        if (vt >= 0) {
            ds.remove(vt);
            System.out.println("Đã xoá sách.");
        } else {
            System.out.println("Không tìm thấy sách!");
        }
    }

    // Cập nhật theo mã (giữ nguyên loại sách)
    public void capNhat(Scanner sc) {
        System.out.print("Nhập mã sách cần cập nhật: ");
        int vt = timViTri(sc.next());
        if (vt < 0) {
            System.out.println("Không tìm thấy sách!");
            return;
        }
        Sach cu = ds.get(vt);
        Sach moi;
        if (cu instanceof SachGiaoKhoa) {
            moi = new SachGiaoKhoa();
        } else {
            moi = new SachThamKhao();
        }
        System.out.println("Nhập thông tin mới:");
        moi.NhapThongTinSach(sc);
        int trung = timViTri(moi.maSach);
        if (trung >= 0 && trung != vt) {
            System.out.println("Mã sách mới bị trùng, huỷ cập nhật!");
            return;
        }
        ds.set(vt, moi);
        System.out.println("Đã cập nhật sách.");
    }

    // Xuất danh sách
    public void xuat() {
        if (ds.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        System.out.println("=== Danh sách " + ds.size() + " cuốn sách ===");
        for (Sach s : ds) {
            s.InThongTinSach();
        }
    }

    // Thống kê theo loại sách (giáo khoa và tham khảo)
    public void thongKe() {
        int slGK = 0, slTK = 0;
        double tongGK = 0, tongTK = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                slGK++;
                tongGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                slTK++;
                tongTK += s.tinhThanhTien();
            }
        }
        System.out.println("=== Thống kê ===");
        System.out.println("Sách giáo khoa : " + slGK + " cuốn, tổng tiền " + tongGK);
        System.out.println("Sách tham khảo : " + slTK + " cuốn, tổng tiền " + tongTK);
        System.out.println("Tổng tiền tất cả sách: " + (tongGK + tongTK));
    }
}

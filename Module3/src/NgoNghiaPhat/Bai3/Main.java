package NgoNghiaPhat.Bai3;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DanhSachSach ds = new DanhSachSach(100);

        // Tạo sẵn dữ liệu mẫu
        ds.them(new SachGiaoKhoa("SGK01", LocalDate.of(2024, 1, 1), 50000, 10, "Kim Dong", true));
        ds.them(new SachGiaoKhoa("SGK02", LocalDate.of(2024, 1, 2), 60000, 5,  "Giao Duc", false));
        ds.them(new SachGiaoKhoa("SGK03", LocalDate.of(2024, 1, 3), 70000, 8,  "Kim Dong", true));
        ds.them(new SachThamKhao("STK01", LocalDate.of(2024, 1, 4), 80000, 3, "Tre", 20000));
        ds.them(new SachThamKhao("STK02", LocalDate.of(2024, 1, 5), 90000, 4, "Giao Duc", 30000));
        ds.them(new SachThamKhao("STK03", LocalDate.of(2024, 1, 6), 100000, 2, "Tre", 25000));

        int chon;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Xuat danh sach sach");
            System.out.println("2. Tong thanh tien Sach Giao Khoa");
            System.out.println("3. Tong thanh tien Sach Tham Khao");
            System.out.println("4. Tim SGK theo nha xuat ban");
            System.out.println("5. Tim thanh tien cao nhat");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    System.out.println(ds);
                    break;
                case 2:
                    System.out.println("Tong thanh tien SGK: " + ds.tinhTongThanhTienSachGiaoKhoa());
                    break;
                case 3:
                    System.out.println("Tong thanh tien STK: " + ds.tinhTongThanhTienSachThamKhao());
                    break;
                case 4:
                    System.out.print("Nhap nha xuat ban can tim: ");
                    String nxb = sc.nextLine();
                    Sach[] kq = ds.timSachGiaoKhoaTheoNhaXuatBan(nxb);
                    if (kq.length == 0) {
                        System.out.println("Khong co SGK nao cua NXB nay.");
                    } else {
                        for (Sach s : kq) System.out.println(s);
                    }
                    break;
                case 5:
                    System.out.println("Thanh tien cao nhat: " + ds.timThanhTienCaoNhat());
                    break;
                case 0:
                    System.out.println("Ket thuc chuong trinh.");
                    break;
                default:
                    System.out.println("Chon sai, nhap lai!");
            }
        } while (chon != 0);

        sc.close();
    }
}
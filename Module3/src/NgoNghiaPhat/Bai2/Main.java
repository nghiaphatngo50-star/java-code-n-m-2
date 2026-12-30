package NgoNghiaPhat.Bai2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<SachGiaoKhoa> dsSGK = new ArrayList<>();
        List<SachThamKhao> dsSTK = new ArrayList<>();

        // Tạo sẵn 3 sách giáo khoa
        dsSGK.add(new SachGiaoKhoa("SGK01", "01/01/2024", 50000, 10, "NXB Kim Dong", "moi"));
        dsSGK.add(new SachGiaoKhoa("SGK02", "02/01/2024", 60000, 5,  "NXB Giao Duc", "cu"));
        dsSGK.add(new SachGiaoKhoa("SGK03", "03/01/2024", 70000, 8,  "NXB Kim Dong", "moi"));

        // Tạo sẵn 3 sách tham khảo
        dsSTK.add(new SachThamKhao("STK01", "04/01/2024", 80000, 3, "NXB Tre", 20000));
        dsSTK.add(new SachThamKhao("STK02", "05/01/2024", 90000, 4, "NXB Giao Duc", 30000));
        dsSTK.add(new SachThamKhao("STK03", "06/01/2024", 100000, 2, "NXB Tre", 25000));

        // 1. Tính tổng thành tiền cho từng loại
        double tongSGK = 0, tongSTK = 0;
        for (SachGiaoKhoa s : dsSGK) tongSGK += s.thanhTien();
        for (SachThamKhao s : dsSTK) tongSTK += s.thanhTien();

        System.out.println("Tong thanh tien SGK: " + tongSGK);
        System.out.println("Tong thanh tien STK: " + tongSTK);

        try (// 2. Tìm SGK theo nhà xuất bản K (nhập từ bàn phím)
		Scanner sc = new Scanner(System.in)) {
			System.out.print("Nhap nha xuat ban K can tim: ");
			String K = sc.nextLine();

			System.out.println("Cac SGK cua NXB " + K + ":");
			boolean found = false;
			for (SachGiaoKhoa s : dsSGK) {
			    if (s.getNhaXuatBan().equalsIgnoreCase(K)) {
			        System.out.println(s);
			        found = true;
			    }
			}
			if (!found) System.out.println("Khong co SGK nao cua NXB nay.");
		}
        // 3. Tìm thành tiền cao nhất (trong tất cả sách)
        double max = -1;
        Sach sachMax = null;

        for (SachGiaoKhoa s : dsSGK) {
            if (s.thanhTien() > max) { max = s.thanhTien(); sachMax = s; }
        }
        for (SachThamKhao s : dsSTK) {
            if (s.thanhTien() > max) { max = s.thanhTien(); sachMax = s; }
        }

        System.out.println("Sach co thanh tien cao nhat:");
        System.out.println(sachMax);
        System.out.println("Thanh tien: " + max);
    }
}
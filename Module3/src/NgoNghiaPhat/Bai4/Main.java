package NgoNghiaPhat.Bai4;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        DanhMucGiaoDich dm = new DanhMucGiaoDich(100);

        // 3 giao dịch vàng
        dm.them(new GiaoDichVang("V01", LocalDate.of(2024, 1, 5),  5_500_000,  10, "SJC"));
        dm.them(new GiaoDichVang("V02", LocalDate.of(2024, 2, 10), 6_000_000,  5,  "PNJ"));
        dm.them(new GiaoDichVang("V03", LocalDate.of(2024, 3, 15), 1_200_000_000, 2, "SJC 9999"));

        // 3 giao dịch tiền tệ
        dm.them(new GiaoDichTienTe("T01", LocalDate.of(2024, 1, 20), 25_000, 1000, 1.0, GiaoDichTienTe.VN));
        dm.them(new GiaoDichTienTe("T02", LocalDate.of(2024, 2, 25), 1.0,   5000, 25_000, GiaoDichTienTe.USD));
        dm.them(new GiaoDichTienTe("T03", LocalDate.of(2024, 3, 30), 1.0,   3000, 27_000, GiaoDichTienTe.EURO));

        System.out.println("===== DANH SACH GIAO DICH =====");
        System.out.println(dm);

        System.out.println("===== KET QUA =====");
        System.out.println("Tong so luong giao dich VANG: " + dm.tinhTongSoLuongTheoLoai(1));
        System.out.println("Tong so luong giao dich TIEN TE: " + dm.tinhTongSoLuongTheoLoai(2));
        System.out.println("Tong so luong TAT CA giao dich: " + dm.tinhTongSoLuongTheoLoai(0));

        System.out.printf("Trung binh thanh tien giao dich tien te: %.2f%n",
                dm.trungBinhThanhTienTienTe());

        System.out.println("Cac giao dich co don gia > 1 ty:");
        GiaoDich[] kq = dm.giaoDichDonGiaTren1Ty();
        if (kq.length == 0) {
            System.out.println("Khong co giao dich nao.");
        } else {
            for (GiaoDich gd : kq) System.out.println(gd);
        }
    }
}
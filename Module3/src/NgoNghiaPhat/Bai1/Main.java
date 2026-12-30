package NgoNghiaPhat.Bai1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Tạo danh sách chuyến xe
        List<ChuyenXe> danhSach = new ArrayList<>();

        // Thêm 2 chuyến xe nội thành
        danhSach.add(new ChuyenXeNoiThanh("NT01", "Nguyen Van A", "51A-12345",
                                          5000000, 1, 25.5));
        danhSach.add(new ChuyenXeNoiThanh("NT02", "Tran Thi B", "51B-67890",
                                          3500000, 2, 18.0));

        // Thêm 2 chuyến xe ngoại thành
        danhSach.add(new ChuyenXeNgoaiThanh("NG01", "Le Van C", "51C-11111",
                                            12000000, "Da Lat", 3));
        danhSach.add(new ChuyenXeNgoaiThanh("NG02", "Pham Thi D", "51D-22222",
                                            8500000, "Vung Tau", 2));

        // Xuất danh sách
        System.out.println("===== DANH SACH CHUYEN XE =====");
        for (ChuyenXe cx : danhSach) {
            System.out.println(cx);
        }

        // Tính tổng doanh thu
        double tongNoiThanh = 0;
        double tongNgoaiThanh = 0;

        for (ChuyenXe cx : danhSach) {
            if (cx instanceof ChuyenXeNoiThanh) {
                tongNoiThanh += cx.getDoanhThu();
            } else if (cx instanceof ChuyenXeNgoaiThanh) {
                tongNgoaiThanh += cx.getDoanhThu();
            }
        }

        double tongTatCa = tongNoiThanh + tongNgoaiThanh;

        // Xuất kết quả
        System.out.println("\n===== TONG KET DOANH THU =====");
        System.out.printf("Tong doanh thu noi thanh : %,.0f VND%n", tongNoiThanh);
        System.out.printf("Tong doanh thu ngoai thanh: %,.0f VND%n", tongNgoaiThanh);
        System.out.printf("TONG DOANH THU TAT CA    : %,.0f VND%n", tongTatCa);
    }
}
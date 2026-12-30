package ngoNghiaPhat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QuanLyPhongHoc ql = new QuanLyPhongHoc();
        Scanner sc = new Scanner(System.in);

        ql.themPhong(new PhongLyThuyet("P1", "A", 50, 5, true));
        ql.themPhong(new PhongMayTinh("P2", "B", 90, 10, 60));
        ql.themPhong(new PhongThiNghiem("P3", "C", 60, 5, "Hoa hoc", 40, false));

        int chon;
        do {
            System.out.println("\n====== MENU QUAN LY PHONG HOC ======");
            System.out.println("1. Thêm phòng học");
            System.out.println("2. Tìm kiếm phòng theo mã");
            System.out.println("3. Xuất toàn bộ danh sách");
            System.out.println("4. Xuất danh sách phòng đạt chuẩn");
            System.out.println("5. Sắp xếp tăng dần theo dãy nhà");
            System.out.println("6. Sắp xếp giảm dần theo diện tích");
            System.out.println("7. Sắp xếp tăng dần theo số bóng đèn");
            System.out.println("8. Cập nhật số máy tính");
            System.out.println("9. Xóa phòng học");
            System.out.println("10. Tính tổng số phòng");
            System.out.println("11. Lấy phòng máy có 60 máy");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    System.out.println("Chọn loại phòng (1: Lý thuyết, 2: Máy tính, 3: Thí nghiệm): ");
                    int loai = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập mã phòng: "); String ma = sc.nextLine();
                    System.out.print("Nhập dãy nhà: "); String day = sc.nextLine();
                    System.out.print("Nhập diện tích: "); double dt = Double.parseDouble(sc.nextLine());
                    System.out.print("Nhập số bóng đèn: "); int den = Integer.parseInt(sc.nextLine());
                    
                    if (loai == 1) {
                        System.out.print("Có máy chiếu không (true/false): "); boolean mc = Boolean.parseBoolean(sc.nextLine());
                        ql.themPhong(new PhongLyThuyet(ma, day, dt, den, mc));
                    } else if (loai == 2) {
                        System.out.print("Nhập số máy tính: "); int may = Integer.parseInt(sc.nextLine());
                        ql.themPhong(new PhongMayTinh(ma, day, dt, den, may));
                    } else if (loai == 3) {
                        System.out.print("Nhập chuyên ngành: "); String nganh = sc.nextLine();
                        System.out.print("Nhập sức chứa: "); int suc = Integer.parseInt(sc.nextLine());
                        System.out.print("Có bồn rửa không (true/false): "); boolean bon = Boolean.parseBoolean(sc.nextLine());
                        ql.themPhong(new PhongThiNghiem(ma, day, dt, den, nganh, suc, bon));
                    }
                    break;
                case 2:
                    System.out.print("Nhập mã phòng cần tìm: ");
                    PhongHoc ph = ql.timKiem(sc.nextLine());
                    if (ph != null) System.out.println(ph);
                    else System.out.println("Không tìm thấy!");
                    break;
                case 3:
                    ql.xuatDanhSach();
                    break;
                case 4:
                    System.out.println("--- PHÒNG ĐẠT CHUẨN ---");
                    for (PhongHoc p : ql.getPhongDatChuan()) System.out.println(p);
                    break;
                case 5:
                    ql.sapXepTangTheoDayNha();
                    System.out.println("Đã sắp xếp tăng theo dãy nhà!");
                    ql.xuatDanhSach();
                    break;
                case 6:
                    ql.sapXepGiamTheoDienTich();
                    System.out.println("Đã sắp xếp giảm theo diện tích!");
                    ql.xuatDanhSach();
                    break;
                case 7:
                    ql.sapXepTangTheoBongDen();
                    System.out.println("Đã sắp xếp tăng theo bóng đèn!");
                    ql.xuatDanhSach();
                    break;
                case 8:
                    System.out.print("Nhập mã phòng máy cần sửa: "); String maSua = sc.nextLine();
                    System.out.print("Nhập số máy mới: "); int mayMoi = Integer.parseInt(sc.nextLine());
                    if (ql.capNhatSoMay(maSua, mayMoi)) System.out.println("Cập nhật thành công!");
                    else System.out.println("Thất bại (Không tìm thấy hoặc không phải phòng máy)!");
                    break;
                case 9:
                    System.out.print("Nhập mã phòng cần xóa: "); String maXoa = sc.nextLine();
                    if (ql.xoaPhong(maXoa)) System.out.println("Đã xóa!");
                    else System.out.println("Hủy xóa hoặc không tìm thấy!");
                    break;
                case 10:
                    System.out.println("Tổng số phòng: " + ql.tongSoPhong());
                    break;
                case 11:
                    System.out.println("--- PHÒNG MÁY CÓ 60 MÁY ---");
                    for (PhongHoc p : ql.getPhongMay60()) System.out.println(p);
                    break;
                case 0:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Chức năng không hợp lệ!");
            }
        } while (chon != 0);
    }
}
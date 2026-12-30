package ngoNghiaPhat;
import java.util.*;

public class QuanLyPhongHoc {
    private List<PhongHoc> dsPhong;

    public QuanLyPhongHoc() {
        dsPhong = new ArrayList<>();
    }

    public boolean themPhong(PhongHoc p) {
        for (PhongHoc ph : dsPhong) {
            if (ph.getMaPhong().equals(p.getMaPhong())) {
                return false; 
            }
        }
        dsPhong.add(p);
        return true;
    }

    public PhongHoc timKiem(String ma) {
        for (PhongHoc ph : dsPhong) {
            if (ph.getMaPhong().equals(ma)) {
                return ph;
            }
        }
        return null;
    }

    public void xuatDanhSach() {
        if (dsPhong.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        for (PhongHoc ph : dsPhong) {
            System.out.println(ph);
        }
    }

    public List<PhongHoc> getPhongDatChuan() {
        List<PhongHoc> ketQua = new ArrayList<>();
        for (PhongHoc ph : dsPhong) {
            if (ph.isDatChuan()) {
                ketQua.add(ph);
            }
        }
        return ketQua;
    }

    public void sapXepTangTheoDayNha() {
        dsPhong.sort(Comparator.comparing(PhongHoc::getDayNha));
    }

    public void sapXepGiamTheoDienTich() {
        dsPhong.sort(Comparator.comparingDouble(PhongHoc::getDienTich).reversed());
    }

    public void sapXepTangTheoBongDen() {
        dsPhong.sort(Comparator.comparingInt(PhongHoc::getSoBongDen));
    }

    public boolean capNhatSoMay(String ma, int soMayMoi) {
        PhongHoc ph = timKiem(ma);
        if (ph != null && ph instanceof PhongMayTinh) {
            ((PhongMayTinh) ph).setSoMayTinh(soMayMoi);
            return true;
        }
        return false;
    }

    public boolean xoaPhong(String ma) {
        PhongHoc ph = timKiem(ma);
        if (ph != null) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Ban co chac chan muon xoa phong " + ma + "? (Y/N): ");
            String traLoi = sc.nextLine();
            if (traLoi.equalsIgnoreCase("Y")) {
                dsPhong.remove(ph);
                return true;
            }
        }
        return false;
    }

    public int tongSoPhong() {
        return dsPhong.size();
    }

    public List<PhongHoc> getPhongMay60() {
        List<PhongHoc> ketQua = new ArrayList<>();
        for (PhongHoc ph : dsPhong) {
            if (ph instanceof PhongMayTinh && ((PhongMayTinh) ph).getSoMayTinh() == 60) {
                ketQua.add(ph);
            }
        }
        return ketQua;
    }
}
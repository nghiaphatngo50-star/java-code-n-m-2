package NgoNghiaPhat.Bai3;

import java.time.LocalDate;

public class SachGiaoKhoa extends Sach {
    private boolean tinhTrang; // true: moi, false: cu

    public SachGiaoKhoa() {}

    public SachGiaoKhoa(String maSach, LocalDate ngayNhap, double donGia,
                        int soLuong, String nhaXuatBan, boolean tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    public boolean getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(boolean tinhTrang) { this.tinhTrang = tinhTrang; }

    @Override
    public double getThanhTien() {
        // moi: soLuong * donGia ; cu: soLuong * donGia * 50%
        return tinhTrang ? getSoLuong() * getDonGia() : getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString() + ", Tinh trang: " + (tinhTrang ? "moi" : "cu");
    }
}
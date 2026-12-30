package NgoNghiaPhat.Bai4;

import java.time.LocalDate;

public class GiaoDichTienTe extends GiaoDich {
    // loaiTienTe: 1 - VN, 2 - USD, 3 - Euro
    public static final int VN = 1;
    public static final int USD = 2;
    public static final int EURO = 3;

    private double tiGia;
    private int loaiTienTe;

    public GiaoDichTienTe() {}

    public GiaoDichTienTe(String maGiaoDich, LocalDate ngayGiaoDich, double donGia,
                          int soLuong, double tiGia, int loaiTienTe) {
        super(maGiaoDich, ngayGiaoDich, donGia, soLuong);
        this.tiGia = tiGia;
        this.loaiTienTe = loaiTienTe;
    }

    public double getTiGia() { return tiGia; }
    public void setTiGia(double tiGia) { this.tiGia = tiGia; }

    public int getLoaiTienTe() { return loaiTienTe; }
    public void setLoaiTienTe(int loaiTienTe) { this.loaiTienTe = loaiTienTe; }

    @Override
    public double getThanhTien() {
        if (loaiTienTe == USD || loaiTienTe == EURO) {
            return soLuong * donGia * tiGia;
        }
        return soLuong * donGia; // VN
    }

    public String tenLoaiTienTe() {
        switch (loaiTienTe) {
            case USD: return "USD";
            case EURO: return "Euro";
            default: return "VN";
        }
    }

    @Override
    public String toString() {
        return "[TIEN TE] " + super.toString() +
               ", Ti gia: " + tiGia + ", Loai tien te: " + tenLoaiTienTe();
    }
}
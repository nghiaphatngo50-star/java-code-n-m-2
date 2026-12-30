package NgoNghiaPhat.Bai2;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoac "cu"

    public SachGiaoKhoa() {}

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia,
                        int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) { this.tinhTrang = tinhTrang; }

    @Override
    public double thanhTien() {
        if (tinhTrang != null && tinhTrang.equalsIgnoreCase("moi")) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString() + ", Tinh trang: " + tinhTrang;
    }
}
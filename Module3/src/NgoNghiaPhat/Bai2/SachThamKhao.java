package NgoNghiaPhat.Bai2;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {}

    public SachThamKhao(String maSach, String ngayNhap, double donGia,
                        int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    public double getThue() { return thue; }
    public void setThue(double thue) { this.thue = thue; }

    @Override
    public double thanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString() + ", Thue: " + thue;
    }
}
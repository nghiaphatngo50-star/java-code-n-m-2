package NgoNghiaPhat.Bai1;

public class ChuyenXeNoiThanh extends ChuyenXe {
    private int soTuyen;
    private double soKm;

    public ChuyenXeNoiThanh() {}

    public ChuyenXeNoiThanh(String maSoChuyen, String hoTenTaiXe, String soXe,
                            double doanhThu, int soTuyen, double soKm) {
        super(maSoChuyen, hoTenTaiXe, soXe, doanhThu);
        this.soTuyen = soTuyen;
        this.soKm = soKm;
    }

    public int getSoTuyen() { return soTuyen; }
    public void setSoTuyen(int soTuyen) { this.soTuyen = soTuyen; }

    public double getSoKm() { return soKm; }
    public void setSoKm(double soKm) { this.soKm = soKm; }

    @Override
    public String getLoai() { return "Noi thanh"; }

    @Override
    public String toString() {
        return "[Noi thanh] " + super.toString() +
               ", So tuyen: " + soTuyen +
               ", So km: " + soKm;
    }
}
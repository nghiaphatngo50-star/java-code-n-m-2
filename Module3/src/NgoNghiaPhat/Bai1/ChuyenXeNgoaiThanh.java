package NgoNghiaPhat.Bai1;

public class ChuyenXeNgoaiThanh extends ChuyenXe {
    private String noiDen;
    private int soNgayDi;

    public ChuyenXeNgoaiThanh() {}

    public ChuyenXeNgoaiThanh(String maSoChuyen, String hoTenTaiXe, String soXe,
                              double doanhThu, String noiDen, int soNgayDi) {
        super(maSoChuyen, hoTenTaiXe, soXe, doanhThu);
        this.noiDen = noiDen;
        this.soNgayDi = soNgayDi;
    }

    public String getNoiDen() { return noiDen; }
    public void setNoiDen(String noiDen) { this.noiDen = noiDen; }

    public int getSoNgayDi() { return soNgayDi; }
    public void setSoNgayDi(int soNgayDi) { this.soNgayDi = soNgayDi; }

    @Override
    public String getLoai() { return "Ngoai thanh"; }

    @Override
    public String toString() {
        return "[Ngoai thanh] " + super.toString() +
               ", Noi den: " + noiDen +
               ", So ngay di: " + soNgayDi;
    }
}
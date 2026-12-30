package NgoNghiaPhat.Bai1;

public abstract class ChuyenXe {
    protected String maSoChuyen;
    protected String hoTenTaiXe;
    protected String soXe;
    protected double doanhThu;

    public ChuyenXe() {}

    public ChuyenXe(String maSoChuyen, String hoTenTaiXe, String soXe, double doanhThu) {
        this.maSoChuyen = maSoChuyen;
        this.hoTenTaiXe = hoTenTaiXe;
        this.soXe = soXe;
        this.doanhThu = doanhThu;
    }

    public String getMaSoChuyen() { return maSoChuyen; }
    public void setMaSoChuyen(String maSoChuyen) { this.maSoChuyen = maSoChuyen; }

    public String getHoTenTaiXe() { return hoTenTaiXe; }
    public void setHoTenTaiXe(String hoTenTaiXe) { this.hoTenTaiXe = hoTenTaiXe; }

    public String getSoXe() { return soXe; }
    public void setSoXe(String soXe) { this.soXe = soXe; }

    public double getDoanhThu() { return doanhThu; }
    public void setDoanhThu(double doanhThu) { this.doanhThu = doanhThu; }

    // Phương thức trừu tượng - mỗi lớp con tự định nghĩa
    public abstract String getLoai();

    @Override
    public String toString() {
        return "Ma: " + maSoChuyen +
               ", Tai xe: " + hoTenTaiXe +
               ", So xe: " + soXe +
               ", Doanh thu: " + doanhThu;
    }
}
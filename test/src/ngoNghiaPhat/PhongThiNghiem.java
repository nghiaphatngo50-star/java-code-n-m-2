package ngoNghiaPhat;

public class PhongThiNghiem extends PhongHoc {
    private String chuyenNganh;
    private int sucChua;
    private boolean coBonRua;

    public PhongThiNghiem(String maPhong, String dayNha, double dienTich, int soBongDen,String chuyenNganh, int sucChua, boolean coBonRua) {
        super(maPhong, dayNha, dienTich, soBongDen);
        this.chuyenNganh = chuyenNganh;
        this.sucChua = sucChua;
        this.coBonRua = coBonRua;
    }
    public String getChuyenNganh() {
        return chuyenNganh;
    }

    public void setChuyenNganh(String chuyenNganh) {
        if (chuyenNganh == null || chuyenNganh.trim().isEmpty()) {
            throw new IllegalArgumentException("Chuyen nganh khong duoc rong!");
        }
        this.chuyenNganh = chuyenNganh;
    }
    public int getSucChua() {
        return sucChua;
    }

    public void setSucChua(int sucChua) {
        if (sucChua <= 0) {
            throw new IllegalArgumentException("Suc chua phai > 0!");
        }
        this.sucChua = sucChua;
    }
    public boolean isCoBonRua() {
        return coBonRua;
    }

    public void setCoBonRua(boolean coBonRua) {
        this.coBonRua = coBonRua;
    }
    @Override
    public boolean isDatChuan() {
		// TODO Auto-generated method stub
        return duAnhSang() && coBonRua;
    }

    @Override
    public String toString() {
        return super.toString() + " | Loai: Thi nghiem | Nganh: " + chuyenNganh + " | Bon rua: " + coBonRua;
    }
}
package ngoNghiaPhat;

public class PhongMayTinh extends PhongHoc {
    private int soMayTinh;

    public PhongMayTinh(String maPhong, String dayNha, double dienTich, int soBongDen, int soMayTinh) {
        super(maPhong, dayNha, dienTich, soBongDen);
        this.soMayTinh = soMayTinh;
    }

    public int getSoMayTinh() { 
    	return soMayTinh; 
    	}
    public void setSoMayTinh(int soMayTinh) { 
    	this.soMayTinh = soMayTinh; 
    	}

    @Override
    public boolean isDatChuan() {
		// TODO Auto-generated method stub
        if (soMayTinh == 0) return false;
        return duAnhSang() && (dienTich / soMayTinh >= 1.5);
    }

    @Override
    public String toString() {
        return super.toString() + " | Loai: May tinh | So may: " + soMayTinh;
    }
}
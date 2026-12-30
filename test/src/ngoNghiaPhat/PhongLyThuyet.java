package ngoNghiaPhat;

public class PhongLyThuyet extends PhongHoc {
	private boolean coMayChieu;

	public PhongLyThuyet(String maPhong, String dayNha, double dienTich, int soBongDen, boolean coMayChieu) {
		super(maPhong, dayNha, dienTich, soBongDen);
		this.coMayChieu = coMayChieu;
	}

	public boolean isCoMayChieu() {
		return coMayChieu;
	}

	public void setCoMayChieu(boolean coMayChieu) {
		this.coMayChieu = coMayChieu;
	}

	@Override
	public boolean isDatChuan() {
		// TODO Auto-generated method stub
		return duAnhSang() && coMayChieu;
	}
	@Override
    public String toString() {
        return super.toString() + " | Loai: Ly thuyet | May chieu: " + coMayChieu;
    }
	

}

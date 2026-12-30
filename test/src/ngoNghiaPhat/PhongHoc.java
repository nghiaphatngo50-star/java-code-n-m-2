package ngoNghiaPhat;

public abstract class PhongHoc {
	protected String maPhong;
    protected String dayNha;
    protected double dienTich;
    protected int soBongDen;
    
    public PhongHoc(String maPhong, String dayNha, double dienTich, int soBongDen) {
        this.maPhong = maPhong;
        this.dayNha = dayNha;
        this.dienTich = dienTich;
        this.soBongDen = soBongDen;
    }
    public String getMaPhong() { 
        return maPhong; 
    }
    public String getDayNha() { 
        return dayNha; 
    }
    public void setDayNha(String dayNha) {
        if (dayNha == null || dayNha.trim().isEmpty()) {
            throw new IllegalArgumentException("Day nha khong duoc rong!");
        }
        this.dayNha = dayNha;
    }
    public double getDienTich() { 
        return dienTich; 
    }
    public void setDienTich(double dienTich) {
        if (dienTich <= 0) {
            throw new IllegalArgumentException("Dien tich phai > 0!");
        }
        this.dienTich = dienTich;
    }
    public int getSoBongDen() { 
        return soBongDen; 
    }
    public void setSoBongDen(int soBongDen) {
        if (soBongDen < 0) {
            throw new IllegalArgumentException("So bong den phai >= 0!");
        }
        this.soBongDen = soBongDen;
    }
    public boolean duAnhSang() {
        if (soBongDen == 0) return false;
        return (dienTich / soBongDen) <= 10;
    }

    public abstract boolean isDatChuan();

    @Override
    public String toString() {
        return String.format("Ma: %-5s | Day: %-5s | DT: %-6.1f | Den: %-3d | Dat chuan: %-5b", 
                maPhong, dayNha, dienTich, soBongDen, isDatChuan());
    }
}
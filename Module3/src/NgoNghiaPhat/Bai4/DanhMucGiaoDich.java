package NgoNghiaPhat.Bai4;

public class DanhMucGiaoDich {
    private GiaoDich[] list;
    private int count;

    public DanhMucGiaoDich(int n) {
        list = new GiaoDich[n];
        count = 0;
    }

    public boolean them(GiaoDich gd) {
        if (count >= list.length) return false;
        list[count++] = gd;
        return true;
    }

    // Tổng số lượng cho từng loại giao dịch
    // loai = 1: Vàng ; 2: Tiền tệ ; 0: Tất cả
    public int tinhTongSoLuongTheoLoai(int loai) {
        int tong = 0;
        for (int i = 0; i < count; i++) {
            if (loai == 0) {
                tong += list[i].getSoLuong();
            } else if (loai == 1 && list[i] instanceof GiaoDichVang) {
                tong += list[i].getSoLuong();
            } else if (loai == 2 && list[i] instanceof GiaoDichTienTe) {
                tong += list[i].getSoLuong();
            }
        }
        return tong;
    }

    // Trung bình thành tiền của giao dịch tiền tệ
    public double trungBinhThanhTienTienTe() {
        double tong = 0;
        int dem = 0;
        for (int i = 0; i < count; i++) {
            if (list[i] instanceof GiaoDichTienTe) {
                tong += list[i].getThanhTien();
                dem++;
            }
        }
        return dem == 0 ? 0 : tong / dem;
    }

    // Lấy các giao dịch có đơn giá > 1 tỷ
    public GiaoDich[] giaoDichDonGiaTren1Ty() {
        GiaoDich[] temp = new GiaoDich[count];
        int k = 0;
        for (int i = 0; i < count; i++) {
            if (list[i].getDonGia() > 1_000_000_000d) {
                temp[k++] = list[i];
            }
        }
        GiaoDich[] kq = new GiaoDich[k];
        System.arraycopy(temp, 0, kq, 0, k);
        return kq;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(list[i].toString()).append("\n");
        }
        return sb.toString();
    }
}
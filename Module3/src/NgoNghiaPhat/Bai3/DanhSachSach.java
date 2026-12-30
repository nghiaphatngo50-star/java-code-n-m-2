package NgoNghiaPhat.Bai3;

public class DanhSachSach {
    private Sach[] list;
    private int count;

    public DanhSachSach(int n) {
        list = new Sach[n];
        count = 0;
    }

    public boolean them(Sach s) {
        if (count >= list.length) return false;
        list[count++] = s;
        return true;
    }

    public double tinhTongThanhTienSachGiaoKhoa() {
        double tong = 0;
        for (int i = 0; i < count; i++) {
            if (list[i] instanceof SachGiaoKhoa) {
                tong += list[i].getThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongThanhTienSachThamKhao() {
        double tong = 0;
        for (int i = 0; i < count; i++) {
            if (list[i] instanceof SachThamKhao) {
                tong += list[i].getThanhTien();
            }
        }
        return tong;
    }

    public Sach[] timSachGiaoKhoaTheoNhaXuatBan(String nxb) {
        Sach[] temp = new Sach[count];
        int k = 0;
        for (int i = 0; i < count; i++) {
            if (list[i] instanceof SachGiaoKhoa &&
                list[i].getNhaXuatBan().equalsIgnoreCase(nxb)) {
                temp[k++] = list[i];
            }
        }
        // cắt mảng cho vừa
        Sach[] kq = new Sach[k];
        System.arraycopy(temp, 0, kq, 0, k);
        return kq;
    }

    public double timThanhTienCaoNhat() {
        double max = 0;
        boolean first = true;
        for (int i = 0; i < count; i++) {
            double t = list[i].getThanhTien();
            if (first || t > max) {
                max = t;
                first = false;
            }
        }
        return max;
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
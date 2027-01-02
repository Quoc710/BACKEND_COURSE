package day04.entity.qltv;

public class TapChi extends TaiLieu {
    private int soPhatHanh;
    private int thangPhatHanh;

    public TapChi(String maTaiLieu, String tenNhaXuatBan, int soBanPhatHanh, int soPhatHanh, int thangPhatHanh) {
        super(maTaiLieu, tenNhaXuatBan, soBanPhatHanh);
        this.soPhatHanh = soPhatHanh;
        if (thangPhatHanh < 1 || thangPhatHanh > 12) {
            throw new IllegalArgumentException("Tháng phát hành phải từ 1 đến 12!");
        }
        this.thangPhatHanh = thangPhatHanh;
    }

    public int getSoPhatHanh() {
        return soPhatHanh;
    }

    public void setSoPhatHanh(int soPhatHanh) {
        this.soPhatHanh = soPhatHanh;
    }

    public int getThangPhatHanh() {
        return thangPhatHanh;
    }

    public void setThangPhatHanh(int thangPhatHanh) {
        if (thangPhatHanh < 1 || thangPhatHanh > 12) {
            throw new IllegalArgumentException("Tháng phát hành phải từ 1 đến 12!");
        }
        this.thangPhatHanh = thangPhatHanh;
    }

    @Override
    public String toString() {
        return "TapChi{" + super.toString() + ", soPhatHanh=" + soPhatHanh + ", thangPhatHanh=" + thangPhatHanh + '}';
    }
}


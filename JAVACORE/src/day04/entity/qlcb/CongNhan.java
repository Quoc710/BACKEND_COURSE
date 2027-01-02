package day04.entity.qlcb;

public class CongNhan extends CanBo {
    private int bac;

    public CongNhan(String hoTen, int tuoi, Gender gioiTinh, String diaChi, int bac) {
        super(hoTen, tuoi, gioiTinh, diaChi);
        if (bac < 1 || bac > 10) {
            throw new IllegalArgumentException("Bậc công nhân phải từ 1 đến 10!");
        }
        this.bac = bac;
    }

    public int getBac() {
        return bac;
    }

    public void setBac(int bac) {
        if (bac < 1 || bac > 10) {
            throw new IllegalArgumentException("Bậc công nhân phải từ 1 đến 10!");
        }
        this.bac = bac;
    }

    @Override
    public String toString() {
        return "CongNhan{" + super.toString() + ", bac=" + bac + '}';
    }
}

